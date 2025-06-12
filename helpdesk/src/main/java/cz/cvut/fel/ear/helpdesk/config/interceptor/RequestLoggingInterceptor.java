package cz.cvut.fel.ear.helpdesk.config.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * RequestLoggingInterceptor is an implementation of the `HandlerInterceptor` interface
 * designed to log basic information about incoming HTTP requests, such as the request
 * method and URI. It enhances visibility into the system's traffic by logging this data
 * at the beginning of request processing.
 * <p>
 * The `preHandle` method is overridden to:
 * - Log the HTTP method and request URI of incoming requests.
 * - Execute any subsequent interceptors and the requested handler by returning `true`.
 * <p>
 * The interceptor is marked as a Spring component using the `@Component` annotation,
 * allowing it to be registered and managed within the Spring application context.
 * <p>
 * This class is typically used in conjunction with a `WebMvcConfigurer` to register
 * it as part of the application's interceptor chain.
 */
@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    /**
     * Logs information about the incoming HTTP request before it is processed by the handler.
     *
     * @param request  the current HTTP request being processed
     * @param response the current HTTP response being prepared
     * @param handler  the chosen handler to execute, for type and/or instance evaluation
     * @return true to proceed with the execution chain, false to abort execution
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        logger.info("➡ Incoming request: [{}] {}", request.getMethod(), request.getRequestURI());
        return true;
    }
}
