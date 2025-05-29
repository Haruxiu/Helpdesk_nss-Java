package cz.cvut.fel.ear.helpdesk.security.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
/*
 * Class representing the status of the login.
 */
public class LoginStatus {
    private boolean loggedIn;
    private boolean success;
    private String username;
    private String jwtToken;
    private String errorMessage;
}

