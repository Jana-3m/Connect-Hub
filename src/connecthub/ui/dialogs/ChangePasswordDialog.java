package connecthub.ui.dialogs;

import connecthub.service.AuthService;
import connecthub.service.ServiceException;
import connecthub.ui.UiSupport;
import connecthub.ui.components.Hint;

import javax.swing.JPasswordField;
import java.awt.Component;
import java.awt.Dimension;

public class ChangePasswordDialog extends FormDialog {

    private final AuthService auth;
    private final JPasswordField current = Hint.password("Current password");
    private final JPasswordField next = Hint.password("At least 6 characters");
    private final JPasswordField confirm = Hint.password("Repeat new password");

    public ChangePasswordDialog(Component parent, AuthService auth) {
        super(parent, "Change password", "Save");
        this.auth = auth;
        current.setPreferredSize(new Dimension(240, 32));
        addField("Current password", current);
        addField("New password", next);
        addField("Confirm", confirm);
        open();
    }

    @Override
    protected void submit() {
        String newPassword = new String(next.getPassword());
        if (!newPassword.equals(new String(confirm.getPassword()))) {
            throw new ServiceException("The new passwords don't match.");
        }
        auth.changePassword(new String(current.getPassword()), newPassword);
        UiSupport.info(this, "Your password was changed.");
    }
}
