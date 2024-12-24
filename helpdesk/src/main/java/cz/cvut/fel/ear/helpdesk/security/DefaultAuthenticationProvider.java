package cz.cvut.fel.ear.helpdesk.security;

import cz.cvut.fel.ear.helpdesk.security.model.UserDetails;
import cz.cvut.fel.ear.helpdesk.service.security.CustomerDetailsService;
import cz.cvut.fel.ear.helpdesk.service.security.EmployeeDetailsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class DefaultAuthenticationProvider implements AuthenticationProvider {
    private static final Logger LOG = LoggerFactory.getLogger(DefaultAuthenticationProvider.class);

    private final CustomerDetailsService customerDetailsService;
    private final EmployeeDetailsService employeeDetailsService;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DefaultAuthenticationProvider(CustomerDetailsService customerDetailsService, EmployeeDetailsService employeeDetailsService, PasswordEncoder passwordEncoder) {
        this.customerDetailsService = customerDetailsService;
        this.employeeDetailsService = employeeDetailsService;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        final String username = authentication.getPrincipal().toString();
        if (LOG.isDebugEnabled()) {
            LOG.debug("Authenticating user {}", username);
        }
        UserDetails userDetails;
        try {
            userDetails = customerDetailsService.loadUserByUsername(username);
        } catch (UsernameNotFoundException e) {
            userDetails = employeeDetailsService.loadUserByUsername(username);
        }

        final String password = (String) authentication.getCredentials();
        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Provided credentials don't match.");
        }
        userDetails.getUser().erasePassword();
        final Authentication token = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities()
        );
        final SecurityContext context = new SecurityContextImpl(token);
        SecurityContextHolder.setContext(context);
        return token;
    }

    @Override
    public boolean supports(Class<?> aClass) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(aClass);
    }
}
