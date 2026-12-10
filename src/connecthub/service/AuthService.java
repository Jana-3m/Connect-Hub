package connecthub.service;

import connecthub.model.Profile;
import connecthub.model.User;
import connecthub.persistence.Repository;
import connecthub.security.PasswordHasher;

import java.time.LocalDate;
import java.util.Optional;

/** Sign up, log in/out and the current session. */
public class AuthService {

    private final Repository<User> users;
    private final Repository<Profile> profiles;
    private final PasswordHasher hasher;
    private User currentUser;

    public AuthService(Repository<User> users, Repository<Profile> profiles, PasswordHasher hasher) {
        this.users = users;
        this.profiles = profiles;
        this.hasher = hasher;
    }

    public User signUp(String email, String username, String password, LocalDate dateOfBirth) {
        Validation.email(email);
        Validation.username(username);
        Validation.password(password);
        Validation.dateOfBirth(dateOfBirth);

        String normalizedEmail = email.trim().toLowerCase();
        String name = username.trim();
        Validation.require(!users.exists(u -> u.getEmail().equalsIgnoreCase(normalizedEmail)),
                "An account with this email already exists.");
        Validation.require(!users.exists(u -> u.getUsername().equalsIgnoreCase(name)),
                "This username is taken.");

        User user = users.save(new User(normalizedEmail, name, hasher.hash(password), dateOfBirth));
        profiles.save(Profile.defaultFor(user.getId()));
        return user;
    }

    /** Logs in with either email or username. */
    public User login(String emailOrUsername, String password) {
        String id = Validation.nonBlank(emailOrUsername, "Email or username");
        User user = users.findFirst(u -> u.getEmail().equalsIgnoreCase(id) || u.getUsername().equalsIgnoreCase(id))
                .filter(u -> hasher.matches(password, u.getPasswordHash()))
                .orElseThrow(() -> new ServiceException("Incorrect email/username or password."));
        user.goOnline();
        users.save(user);
        currentUser = user;
        return user;
    }

    public void logout() {
        if (currentUser != null) {
            users.findById(currentUser.getId()).ifPresent(u -> {
                u.goOffline();
                users.save(u);
            });
            currentUser = null;
        }
    }

    public void changePassword(String currentPassword, String newPassword) {
        User user = requireCurrentUser();
        Validation.require(hasher.matches(currentPassword, user.getPasswordHash()), "Current password is incorrect.");
        Validation.password(newPassword);
        user.changePasswordHash(hasher.hash(newPassword));
        users.save(user);
    }

    public Optional<User> currentUser() {
        return Optional.ofNullable(currentUser);
    }

    public User requireCurrentUser() {
        if (currentUser == null) {
            throw new ServiceException("You are not logged in.");
        }
        return currentUser;
    }
}
