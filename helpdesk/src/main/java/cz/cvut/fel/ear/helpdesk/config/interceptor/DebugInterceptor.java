package cz.cvut.fel.ear.helpdesk.config.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * DebugInterceptor is an implementation of the `HandlerInterceptor` interface
 * and is designed to log request headers and parameters for debugging purposes.
 * <p>
 * This class ensures that debugging information about each request is available in the console.
 */
@Component
public class DebugInterceptor implements HandlerInterceptor {
    /**
     * Prints debug information about the incoming HTTP request before it is processed by the handler.
     * This includes all request headers and parameters.
     *
     * @param request  the current HTTP request being processed, containing headers and parameters to be logged
     * @param response the current HTTP response being prepared
     * @param handler  the chosen handler to execute, for type and/or instance evaluation
     * @return true to proceed with the execution chain, false to abort execution
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        System.out.println("🔍 Headers:");
        request.getHeaderNames().asIterator().forEachRemaining(name -> {
            System.out.println(name + ": " + request.getHeader(name));
        });

        System.out.println("📦 Parameters:");
        request.getParameterMap().forEach((k, v) -> System.out.println(k + ": " + String.join(",", v)));

        return true;
    }
}
