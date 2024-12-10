package cz.cvut.fel.ear.helpdesk.exception;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(String message) {
        super(message);
    }

    public AlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

    public static AlreadyExistsException create(String resourceName, Object identifier) {
        return new AlreadyExistsException(resourceName + " identified by " + identifier + " already exists.");
    }
}
