package com.example.multilang.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoggingInterceptor implements HandlerInterceptor {
    private static final Logger log = LoggerFactory.getLogger(LoggingInterceptor.class);
    private static final String ATTR = "_startTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(ATTR, System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Object v = request.getAttribute(ATTR);
        if (v instanceof Long start) {
            long took = System.currentTimeMillis() - start;
            String uri = request.getRequestURI();
            String method = request.getMethod();
            int status = response.getStatus();
            log.info("[{}] {} -> {} ({} ms)", method, uri, status, took);
        }
    }
}
