package cz.cvut.fel.ear.helpdesk.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import cz.cvut.fel.ear.helpdesk.security.JwtAuthenticationFilter;
import cz.cvut.fel.ear.helpdesk.security.JwtUtil;
import cz.cvut.fel.ear.helpdesk.security.authProvider.DefaultAuthenticationProvider;
import cz.cvut.fel.ear.helpdesk.security.authProvider.JwtAuthenticationProvider;
import cz.cvut.fel.ear.helpdesk.security.authentication.AuthenticationFailure;
import cz.cvut.fel.ear.helpdesk.security.authentication.AuthenticationSuccess;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * SecurityConfig is a configuration class that defines security settings for the application.
 * It utilizes Spring Security to configure access control, authentication providers, and security filters.
 * This configuration is not applied in the "test" profile.
 * <p>
 * Key Features:
 * - Enables web and method-level security using annotations.
 * - Configures security filters and authentication mechanisms.
 * - Allows cross-origin resource sharing (CORS) for development purposes.
 * - Handles authentication success and failure scenarios using custom handlers.
 * - Provides bean definitions for SecurityFilterChain and AuthenticationManager.
 * <p>
 * Annotations:
 * - {@code @Configuration}: Marks this class as a source of bean definitions.
 * - {@code @EnableWebSecurity}: Enables web-based security for the application.
 * - {@code @EnableMethodSecurity}: Allows securing methods using annotations like {@code @PreAuthorize}.
 * - {@code @Profile("!test")}: Ensures this configuration is not used in the "test" profile.
 * <p>
 * Components:
 * - {@code SecurityFilterChain}: Configures HTTP security, including authorization rules, form login,
 * exception handling, and filter chaining. Uses JSON-based success and failure handlers for authentication.
 * - {@code AuthenticationManager}: Combines multiple authentication providers (e.g.,
 * {@code DefaultAuthenticationProvider} and {@code JwtAuthenticationProvider}) to handle authentication.
 * - {@code JwtAuthenticationFilter}: A custom filter for handling JWT-based authentication.
 * - {@code CorsConfigurationSource}: Configures CORS settings to allow development clients to interact with APIs.
 */
@Configuration
@EnableWebSecurity     // Allows Spring Security
@EnableMethodSecurity // Allow methods to be secured using annotation @PreAuthorize and @PostAuthorize
@Profile("!test")   // Tests should not use this configuration
public class SecurityConfig {

    private final ObjectMapper objectMapper;
    private final DefaultAuthenticationProvider defaultAuthenticationProvider;
    private final JwtAuthenticationProvider jwtAuthenticationProvider;
    private final JwtUtil jwtUtil;

    public SecurityConfig(ObjectMapper objectMapper,
                          DefaultAuthenticationProvider defaultAuthenticationProvider,
                          JwtAuthenticationProvider jwtAuthenticationProvider,
                          JwtUtil jwtUtil
    ) {
        this.objectMapper = objectMapper;
        this.defaultAuthenticationProvider = defaultAuthenticationProvider;
        this.jwtAuthenticationProvider = jwtAuthenticationProvider;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Configures the security filter chain for the application.
     *
     * @param http                    the HttpSecurity object to configure security settings
     * @param jwtAuthenticationFilter the JWT authentication filter to be added to the filter chain
     * @return the configured SecurityFilterChain
     * @throws Exception if an error occurs during configuration
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
        final AuthenticationSuccess authSuccess = authenticationSuccess();
        // Allow through everything, it will be dealt with using security annotations on methods
        http.authorizeHttpRequests((auth) -> {
                    auth.requestMatchers("/api/v1/test").permitAll();
                    auth.requestMatchers("/api/v1/employees").hasAnyRole("EMPLOYEE");
                    auth.requestMatchers("/api/v1/customers").hasAnyRole("CUSTOMER");
                    auth.anyRequest().authenticated();
//                    auth.anyRequest().permitAll(); // for development
                })
//                .authenticationProvider(defaultAuthenticationProvider)
//                .authenticationProvider(jwtAuthenticationProvider)

                // Return 401 by default when attempting to access a secured endpoint
                .exceptionHandling(ehc -> ehc.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                // Disable CSRF for simplicity
                .csrf(AbstractHttpConfigurer::disable)
                // Enable CORS (needed for local development of frontend)
                .cors(conf -> conf.configurationSource(corsConfigurationSource()))
                .headers(customizer -> customizer.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
                // Use custom success and failure handlers (return JSON for React frontend)
                .formLogin(fl -> fl
                        .successHandler(authSuccess)
                        .failureHandler(authenticationFailureHandler())
                        .permitAll()
                )
                .logout(lgt -> lgt.logoutSuccessHandler(authSuccess).permitAll());

        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private AuthenticationFailure authenticationFailureHandler() {
        return new AuthenticationFailure(objectMapper);
    }

    private AuthenticationSuccess authenticationSuccess() {
        return new AuthenticationSuccess(objectMapper, jwtUtil);
    }

    private CorsConfigurationSource corsConfigurationSource() {
        // We're allowing all methods from all origins so that the application API is usable also by other clients
        // than just the UI.
        // This behavior can be restricted later.
        CorsConfiguration configuration = new CorsConfiguration();
        // AllowCredentials requires a particular origin configured, * is rejected by the browser
        configuration.setAllowCredentials(true);
//        configuration.setAllowedOrigins(List.of("http://localhost:3000"));
//        configuration.setAllowedOrigins(List.of("*"));
//        configuration.setAllowedMethods(List.of("*"));
        configuration.addExposedHeader(HttpHeaders.LOCATION);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(List.of(
                defaultAuthenticationProvider,
                jwtAuthenticationProvider
        ));
    }
}
