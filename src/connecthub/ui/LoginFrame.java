package connecthub.ui;

import connecthub.AppContext;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.Hint;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

/** Log in or create an account. */
public class LoginFrame extends JFrame {

    private final AppContext ctx;

    public LoginFrame(AppContext ctx) {
        super("Connect Hub");
        this.ctx = ctx;
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        CardLayout cards = new CardLayout();
        JPanel forms = new JPanel(cards);
        forms.setOpaque(false);
        forms.add(withSwitch(loginForm(), "New here?", "Create an account", () -> cards.show(forms, "signup")), "login");
        forms.add(withSwitch(signUpForm(), "Already have an account?", "Log in", () -> cards.show(forms, "login")), "signup");

        JPanel card = Theme.card(new BorderLayout(0, 12));
        card.setBorder(Theme.cardBorder(20));
        JLabel brand = Theme.label("Connect Hub", Theme.TITLE.deriveFont(26f), Theme.PRIMARY);
        JLabel tagline = Theme.muted("Stay close to your friends and groups.");
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setOpaque(false);
        top.add(brand);
        top.add(tagline);
        card.add(top, BorderLayout.NORTH);
        card.add(forms, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(400, 520));

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Theme.BACKGROUND);
        root.add(card);
        setContentPane(root);
        setSize(560, 600);
        setLocationRelativeTo(null);
    }

    private JComponent loginForm() {
        JTextField id = Hint.field("you@example.com");
        JPasswordField password = Hint.password("Your password");
        FlatButton login = FlatButton.primary("Log in", null);
        login.addActionListener(e -> UiSupport.run(this,
                () -> ctx.auth().login(id.getText(), new String(password.getPassword())),
                this::openMain));
        password.addActionListener(e -> login.doClick());
        id.addActionListener(e -> password.requestFocusInWindow());
        return form(field("Email or username", id), field("Password", password), login);
    }

    private JComponent signUpForm() {
        JTextField email = Hint.field("you@example.com");
        JTextField username = Hint.field("3-20 letters, digits, . or _");
        JPasswordField password = Hint.password("At least 6 characters");
        JPasswordField confirm = Hint.password("Repeat password");
        JSpinner dob = dateSpinner();

        FlatButton signUp = FlatButton.primary("Create account", e -> UiSupport.run(this, () -> {
            String pw = new String(password.getPassword());
            if (!pw.equals(new String(confirm.getPassword()))) {
                throw new connecthub.service.ServiceException("Passwords don't match.");
            }
            LocalDate birth = ((Date) dob.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            ctx.auth().signUp(email.getText(), username.getText(), pw, birth);
            ctx.auth().login(email.getText(), pw);
        }, this::openMain));
        return form(field("Email", email), field("Username", username), field("Password", password),
                field("Confirm password", confirm), field("Date of birth", dob), signUp);
    }

    private static JComponent withSwitch(JComponent form, String question, String linkText, Runnable onClick) {
        JLabel link = Theme.label(linkText, Theme.BOLD, Theme.PRIMARY);
        link.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        link.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { onClick.run(); }
        });
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        footer.setOpaque(false);
        footer.add(Theme.muted(question));
        footer.add(link);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(form, BorderLayout.NORTH);
        wrapper.add(footer, BorderLayout.SOUTH);
        return wrapper;
    }

    private static JSpinner dateSpinner() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.YEAR, -20);
        JSpinner spinner = new JSpinner(new SpinnerDateModel(cal.getTime(), null, new Date(), Calendar.DAY_OF_MONTH));
        spinner.setEditor(new JSpinner.DateEditor(spinner, "yyyy-MM-dd"));
        return spinner;
    }

    private static JComponent field(String label, JComponent input) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        JLabel l = Theme.label(label, Theme.SMALL, Theme.MUTED);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        p.add(l);
        p.add(input);
        return p;
    }

    private static JComponent form(JComponent... rows) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Theme.SURFACE);
        p.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        for (JComponent row : rows) {
            row.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.add(row);
            p.add(javax.swing.Box.createVerticalStrut(10));
        }
        return p;
    }

    private void openMain() {
        new MainFrame(ctx).setVisible(true);
        dispose();
    }
}
