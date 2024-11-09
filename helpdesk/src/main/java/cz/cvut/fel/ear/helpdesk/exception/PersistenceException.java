package cz.cvut.fel.ear.helpdesk.exception;

import cz.cvut.fel.ear.helpdesk.exception.EarException;

public class PersistenceException extends EarException {

    public PersistenceException(String message, Throwable cause) {
        super(message, cause);
    }

    public PersistenceException(Throwable cause) {
        super(cause);
    }
}
