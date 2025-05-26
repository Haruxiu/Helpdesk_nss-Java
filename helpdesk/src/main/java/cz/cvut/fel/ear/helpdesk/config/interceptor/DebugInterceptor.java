package cz.cvut.fel.ear.helpdesk.config.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class DebugInterceptor implements HandlerInterceptor {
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