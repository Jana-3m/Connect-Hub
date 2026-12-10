package connecthub.ui.components;

import connecthub.persistence.MediaStore;
import connecthub.ui.Theme;
import connecthub.ui.UiSupport;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;

/**
 * Text box with an optional photo and one or more submit buttons
 * (e.g. "Post" and "Add to story").
 */
public class Composer extends JPanel {

    /** What happens when a submit button is pressed. */
    @FunctionalInterface
    public interface Submit {
        void accept(String text, String storedImagePath);
    }

    private final MediaStore media;
    private final JTextArea text;
    private final JLabel imageLabel = Theme.muted("");
    private final FlatButton removeImage;
    private final JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
    private File image;

    public Composer(MediaStore media, String placeholder) {
        super(new BorderLayout(0, 8));
        this.media = media;
        setBackground(Theme.SURFACE);
        setBorder(Theme.cardBorder(12));

        text = Hint.area(placeholder, 3);

        removeImage = FlatButton.neutral("x", e -> setImage(null));
        removeImage.setVisible(false);
        JPanel left = UiSupport.row(FlatButton.neutral("Add photo", e -> {
            File f = UiSupport.chooseImage(this);
            if (f != null) setImage(f);
        }), imageLabel, removeImage);

        buttons.setOpaque(false);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(left, BorderLayout.WEST);
        bottom.add(buttons, BorderLayout.EAST);

        add(text, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    public Composer addAction(String label, FlatButton.Style style, Submit submit, Runnable onSuccess) {
        buttons.add(new FlatButton(label, style, e -> UiSupport.run(this, () -> {
            String stored = image == null ? null : media.importImage(image);
            submit.accept(text.getText(), stored);
        }, () -> {
            clear();
            if (onSuccess != null) onSuccess.run();
        })));
        return this;
    }

    private void setImage(File file) {
        image = file;
        imageLabel.setText(file == null ? "" : file.getName());
        removeImage.setVisible(file != null);
        revalidate();
    }

    public void clear() {
        text.setText("");
        setImage(null);
    }
}
