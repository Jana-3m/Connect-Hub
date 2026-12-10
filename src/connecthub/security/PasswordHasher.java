package connecthub.security;

/**
 * Strategy for hashing passwords, so the algorithm can be swapped without
 * touching the authentication logic.
 */
public interface PasswordHasher {

    String hash(String rawPassword);

    boolean matches(String rawPassword, String storedHash);
}
