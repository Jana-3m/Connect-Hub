package connecthub.model;

import java.time.LocalDate;
import java.util.Objects;

public class User extends Entity {

    private String email;
    private String username;
    private String passwordHash;
    private LocalDate dateOfBirth;
    private UserStatus status = UserStatus.OFFLINE;

    private User() {
        // for JSON
    }

    public User(String email, String username, String passwordHash, LocalDate dateOfBirth) {
        this.email = Objects.requireNonNull(email).trim().toLowerCase();
        this.username = Objects.requireNonNull(username).trim();
        this.passwordHash = Objects.requireNonNull(passwordHash);
        this.dateOfBirth = Objects.requireNonNull(dateOfBirth);
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public UserStatus getStatus() {
        return status;
    }

    public boolean isOnline() {
        return status == UserStatus.ONLINE;
    }

    public void goOnline() {
        status = UserStatus.ONLINE;
    }

    public void goOffline() {
        status = UserStatus.OFFLINE;
    }

    public void changePasswordHash(String newHash) {
        this.passwordHash = Objects.requireNonNull(newHash);
    }

    @Override
    public String toString() {
        return username;
    }
}
