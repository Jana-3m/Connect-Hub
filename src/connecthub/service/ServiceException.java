package connecthub.service;

/**
 * A business rule was broken (bad input, missing permission, ...).
 * The message is meant to be shown to the user as is.
 */
public class ServiceException extends RuntimeException {

    public ServiceException(String message) {
        super(message);
    }
}
