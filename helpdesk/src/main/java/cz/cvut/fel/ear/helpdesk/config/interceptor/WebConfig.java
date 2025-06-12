package cz.cvut.fel.ear.helpdesk.config.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * WebConfig is a Spring configuration class that implements the WebMvcConfigurer interface.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final RequestLoggingInterceptor requestLoggingInterceptor;
    private final RequestTimingInterceptor requestTimingInterceptor;
    private final DebugInterceptor debugInterceptor;

    @Autowired
    public WebConfig(
            RequestLoggingInterceptor requestLoggingInterceptor,
            RequestTimingInterceptor requestTimingInterceptor,
            DebugInterceptor debugInterceptor
    ) {
        this.requestLoggingInterceptor = requestLoggingInterceptor;
        this.requestTimingInterceptor = requestTimingInterceptor;
        this.debugInterceptor = debugInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(requestLoggingInterceptor);
        registry.addInterceptor(requestTimingInterceptor);
        registry.addInterceptor(debugInterceptor);
    }
}
