package connecthub.ui.dialogs;

import connecthub.ui.Theme;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;

import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;

/**
 * A modal form with labelled fields and Cancel / Submit buttons.
 * Subclasses add fields and implement {@link #submit()} (Template Method).
 */
abstract class FormDialog extends JDialog {

    private final JPanel fields = new JPanel(new GridBagLayout());
    private int row;

    protected FormDialog(Component parent, String title, String submitLabel) {
        super(SwingUtilities.getWindowAncestor(parent), title, ModalityType.APPLICATION_MODAL);
        fields.setBorder(Theme.padding(16));
        JPanel buttons = UiSupport.row(
                FlatButton.neutral("Cancel", e -> dispose()),
                FlatButton.primary(submitLabel, e -> UiSupport.run(this, this::submit, this::dispose)));
        buttons.setBorder(Theme.padding(10));
        JPanel south = new JPanel(new BorderLayout());
        south.add(buttons, BorderLayout.EAST);
        getContentPane().add(fields, BorderLayout.CENTER);
        getContentPane().add(south, BorderLayout.SOUTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    protected void addField(String label, JComponent field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row++;
        c.insets = new Insets(4, 0, 4, 10);
        c.anchor = GridBagConstraints.NORTHWEST;
        fields.add(new JLabel(label), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 0, 4, 0);
        fields.add(field, c);
    }

    /** Validates and saves. Throw a ServiceException to keep the dialog open. */
    protected abstract void submit();

    protected void open() {
        pack();
        setMinimumSize(getSize());
        Window owner = getOwner();
        setLocationRelativeTo(owner);
    }
}
