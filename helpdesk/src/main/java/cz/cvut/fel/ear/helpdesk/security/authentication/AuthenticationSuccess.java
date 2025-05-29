package cz.cvut.fel.ear.helpdesk.security.authentication;

import com.fasterxml.jackson.databind.ObjectMapper;
import cz.cvut.fel.ear.helpdesk.security.JwtUtil;
import cz.cvut.fel.ear.helpdesk.security.model.LoginStatus;
import cz.cvut.fel.ear.helpdesk.security.model.UserDetails;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AuthenticationSuccess implements AuthenticationSuccessHandler, LogoutSuccessHandler {
    private static final Logger LOG = Logger.getLogger(AuthenticationSuccess.class.getName());

    private final ObjectMapper mapper;
    private final JwtUtil jwtUtil;

    public AuthenticationSuccess(ObjectMapper mapper, JwtUtil jwtUtil) {
        this.mapper = mapper;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Method is called when authentication is successful.
     *
     * @param httpServletRequest  request
     * @param httpServletResponse response
     * @param authentication      authentication
     */
    @Override
    public void onAuthenticationSuccess(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
                                        Authentication authentication) throws IOException {
        final String username = getUsername(authentication);
        if (LOG.isLoggable(Level.FINEST)) {
            LOG.log(Level.FINEST, "Successfully authenticated user {}", username);
        }
        final String token = jwtUtil.generateToken(username);
        final LoginStatus loginStatus = new LoginStatus(true, authentication.isAuthenticated(), username, token, null);

        if (LOG.isLoggable(Level.FINEST)) {
            LOG.log(Level.FINEST, "Generated JWT token for user {}", username);
        }

        httpServletResponse.setContentType("application/json");
        httpServletResponse.setCharacterEncoding("UTF-8");
        mapper.writeValue(httpServletResponse.getOutputStream(), loginStatus);
    }

    private String getUsername(Authentication authentication) {
        if (authentication == null) {
            return "";
        }
        return ((UserDetails) authentication.getPrincipal()).getUsername();
    }

    @Override
    public void onLogoutSuccess(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
                                Authentication authentication) throws IOException {
        if (LOG.isLoggable(Level.FINEST)) {
            LOG.log(Level.FINEST, "Successfully logout user {}", getUsername(authentication));
        }
        final LoginStatus loginStatus = new LoginStatus(false, true, null, null, null);
        httpServletResponse.setContentType("application/json");
        httpServletResponse.setCharacterEncoding("UTF-8");
        mapper.writeValue(httpServletResponse.getOutputStream(), loginStatus);
    }
}
