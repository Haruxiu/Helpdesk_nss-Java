package cz.cvut.fel.ear.helpdesk.config.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * RequestTimingInterceptor is an implementation of the `HandlerInterceptor` interface
 * designed to measure and log the duration of HTTP request processing. It calculates
 * the time taken for a request by capturing the start time before the request is handled
 * and logging the elapsed time after the request is completed.
 * <p>
 * This interceptor can be registered within the Spring application's interceptor chain
 * using a `WebMvcConfigurer` implementation, enabling precise monitoring of request
 * processing times across controllers.
 * <p>
 * The `preHandle` method initializes the timing by storing the start time as a request
 * attribute, allowing the `afterCompletion` method to compute and log the total time taken
 * for the request once completed. Logged information includes the HTTP method, URI,
 * and the computed duration in milliseconds.
 * <p>
 * Features:
 * - Captures start time at the beginning of the request processing.
 * - Calculates and logs the total time taken for the request to complete.
 * - Provides detailed information about the request, such as the HTTP method and URI.
 */
@Component
public class RequestTimingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(RequestTimingInterceptor.class);
    private static final String START_TIME_ATTR = "startTime";

    /**
     * This method is executed before the handler method is invoked. It initializes the request timing
     * by storing the current system time as a request attribute. This is used later to measure the
     * duration of the request.
     *
     * @param request  the HttpServletRequest object containing client request information
     * @param response the HttpServletResponse object for sending the response
     * @param handler  the handler (or handler object) chosen to execute the request
     * @return true to indicate that the request processing should proceed to the next interceptor
     * or the handler itself
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(START_TIME_ATTR, System.currentTimeMillis());
        return true;
    }

    /**
     * This method is executed after the completion of the HTTP request. It calculates the duration
     * of the request by determining the difference between the time stored at the start of the request
     * and the current system time at the point of completion. This duration is then logged along with
     * the HTTP method and requested URI.
     *
     * @param request  the HttpServletRequest object that provides request information for the incoming HTTP call
     * @param response the HttpServletResponse object that provides information to generate the response for the HTTP call
     * @param handler  the handler (or {@code @Controller} method) that started the processing of the request
     * @param ex       an optional exception that might have been thrown during request processing; can be null if no exception occurred
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Long startTime = (Long) request.getAttribute(START_TIME_ATTR);
        long duration = System.currentTimeMillis() - startTime;
        logger.info("⏱ [{}] {} took {} ms", request.getMethod(), request.getRequestURI(), duration);
    }
}