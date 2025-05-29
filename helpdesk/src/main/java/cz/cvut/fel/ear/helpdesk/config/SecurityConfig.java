package cz.cvut.fel.ear.helpdesk.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import cz.cvut.fel.ear.helpdesk.security.DefaultAuthenticationProvider;
import cz.cvut.fel.ear.helpdesk.security.JwtAuthenticationFilter;
import cz.cvut.fel.ear.helpdesk.security.JwtAuthenticationProvider;
import cz.cvut.fel.ear.helpdesk.security.JwtUtil;
import cz.cvut.fel.ear.helpdesk.security.authentication.AuthenticationFailure;
import cz.cvut.fel.ear.helpdesk.security.authentication.AuthenticationSuccess;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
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
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .authenticationProvider(defaultAuthenticationProvider)
                .authenticationProvider(jwtAuthenticationProvider)
                .build();
    }
}
