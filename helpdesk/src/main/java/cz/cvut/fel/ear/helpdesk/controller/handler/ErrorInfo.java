package cz.cvut.fel.ear.helpdesk.controller.handler;

import lombok.Getter;
import lombok.Setter;

/*
 * Class representing error information.
 * It contains a message and the request URI that caused the error.
 */
@Getter
@Setter
public class ErrorInfo {
    private String message;

    private String requestUri;

    public ErrorInfo(String message, String requestUri) {
        this.message = message;
        this.requestUri = requestUri;
    }

    @Override
    public String toString() {
        return "ErrorInfo{" + requestUri + ", message = " + message + "}";
    }
}
