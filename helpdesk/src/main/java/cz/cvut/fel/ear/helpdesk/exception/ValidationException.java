package cz.cvut.fel.ear.helpdesk.exception;

/**
 * Handles validation errors in the application.
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}
