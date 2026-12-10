package connecthub.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

/** Input rules shared by the services. */
final class Validation {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern USERNAME = Pattern.compile("^[A-Za-z0-9_.]{3,20}$");
    static final int MIN_PASSWORD = 6;
    static final int MIN_AGE = 13;
    static final int MAX_POST_LENGTH = 2000;

    private Validation() {
    }

    static void require(boolean condition, String message) {
        if (!condition) {
            throw new ServiceException(message);
        }
    }

    static void email(String email) {
        require(email != null && EMAIL.matcher(email.trim()).matches(), "Please enter a valid email address.");
    }

    static void username(String username) {
        require(username != null && USERNAME.matcher(username.trim()).matches(),
                "Username must be 3-20 characters: letters, digits, '.' or '_'.");
    }

    static void password(String password) {
        require(password != null && password.length() >= MIN_PASSWORD,
                "Password must be at least " + MIN_PASSWORD + " characters.");
    }

    static void dateOfBirth(LocalDate dob) {
        require(dob != null, "Please enter your date of birth.");
        require(dob.isBefore(LocalDate.now()), "Date of birth must be in the past.");
        require(Period.between(dob, LocalDate.now()).getYears() >= MIN_AGE,
                "You must be at least " + MIN_AGE + " years old.");
    }

    static void content(String text, String imagePath) {
        boolean hasText = text != null && !text.isBlank();
        boolean hasImage = imagePath != null && !imagePath.isBlank();
        require(hasText || hasImage, "Write something or attach an image.");
        require(text == null || text.length() <= MAX_POST_LENGTH,
                "Posts are limited to " + MAX_POST_LENGTH + " characters.");
    }

    static String nonBlank(String value, String fieldName) {
        require(value != null && !value.isBlank(), fieldName + " is required.");
        return value.trim();
    }
}
