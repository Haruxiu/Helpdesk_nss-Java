package cz.cvut.fel.ear.helpdesk.security.model;

import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.*;

/**
 * Class representing the user details.
 */
public class UserDetails implements org.springframework.security.core.userdetails.UserDetails {
    @Getter
    private final User user;

    private final Set<GrantedAuthority> authorities;

    public UserDetails(User user) {
        Objects.requireNonNull(user);
        this.user = user;
        this.authorities = new HashSet<>();
        // add role based on user class
        authorities.add(new SimpleGrantedAuthority("ROLE_" + user.getClass().getSimpleName().toUpperCase()));
        if (user instanceof Employee employee) {
            //add role based on employee role
            authorities.add(new SimpleGrantedAuthority(employee.getRole().toString()));
        }
    }

    public UserDetails(User user, Collection<GrantedAuthority> authorities) {
        Objects.requireNonNull(user);
        Objects.requireNonNull(authorities);
        this.user = user;
        this.authorities = new HashSet<>();
        this.authorities.addAll(authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.unmodifiableCollection(authorities);
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
