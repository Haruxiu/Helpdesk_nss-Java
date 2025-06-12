package cz.cvut.fel.ear.helpdesk.security.authProvider;

import cz.cvut.fel.ear.helpdesk.security.JwtAuthenticationToken;
import cz.cvut.fel.ear.helpdesk.security.JwtUtil;
import cz.cvut.fel.ear.helpdesk.security.model.UserDetails;
import cz.cvut.fel.ear.helpdesk.service.security.UserDetailsService;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class JwtAuthenticationProvider implements AuthenticationProvider {
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public JwtAuthenticationProvider(UserDetailsService userDetailsService, JwtUtil jwtUtil) {
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Authenticates user based on provided JWT token.
     *
     * @param authentication authentication token containing JWT
     * @return authenticated token
     * @throws AuthenticationException if the JWT is invalid or user not found
     */
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String jwtToken = (String) authentication.getCredentials();

        if (!jwtUtil.validateJwtToken(jwtToken)) {
            throw new BadCredentialsException("Invalid JWT token");
        }
        String username = jwtUtil.getUsernameFromToken(jwtToken);
        UserDetails userDetails;

        try {
            userDetails = userDetailsService.loadUserByUsername(username);
        } catch (UsernameNotFoundException e) {
            throw new BadCredentialsException("User not found.");
        }

        return new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities()
        );

    }

    /**
     * Indicates whether this provider supports the specified authentication token type.
     *
     * @param aClass the class of the authentication token
     * @return true if the provider supports the token type, false otherwise
     */
    @Override
    public boolean supports(Class<?> aClass) {
        return JwtAuthenticationToken.class.isAssignableFrom(aClass);
    }
}
