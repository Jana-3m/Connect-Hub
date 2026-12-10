package connecthub.ui.dialogs;

import connecthub.AppContext;
import connecthub.model.Group;
import connecthub.ui.UiSupport;
import connecthub.ui.components.FlatButton;
import connecthub.ui.components.Hint;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.Dimension;
import java.io.File;
import java.util.Optional;

public class CreateGroupDialog extends FormDialog {

    private final AppContext ctx;
    private final long creatorId;
    private final JTextField name = Hint.field("3-40 characters");
    private final JTextArea description = Hint.area("What is this group about?", 4);
    private final FlatButton photoButton = FlatButton.neutral("Choose photo...", null);
    private File photo;
    private Group created;

    public CreateGroupDialog(Component parent, AppContext ctx, long creatorId) {
        super(parent, "Create a group", "Create");
        this.ctx = ctx;
        this.creatorId = creatorId;
        name.setPreferredSize(new Dimension(280, 32));
        photoButton.addActionListener(e -> {
            File f = UiSupport.chooseImage(this);
            if (f != null) {
                photo = f;
                photoButton.setText(f.getName());
            }
        });
        JScrollPane scroll = new JScrollPane(description);
        scroll.setPreferredSize(new Dimension(280, 90));
        addField("Name", name);
        addField("Description", scroll);
        addField("Photo", photoButton);
        open();
    }

    @Override
    protected void submit() {
        String photoPath = photo == null ? null : ctx.media().importImage(photo);
        created = ctx.groups().create(creatorId, name.getText(), description.getText(), photoPath);
    }

    public Optional<Group> createdGroup() {
        return Optional.ofNullable(created);
    }
}
