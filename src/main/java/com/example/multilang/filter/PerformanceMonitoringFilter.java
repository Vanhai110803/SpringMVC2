package com.example.multilang.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Performance Monitoring Filter
 * Đo thời gian xử lý của mỗi HTTP request
 * Cảnh báo nếu request xử lý quá chậm
 */
public class PerformanceMonitoringFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceMonitoringFilter.class);
    
    // Ngưỡng cảnh báo: 2000ms = 2 giây
    private static final long SLOW_REQUEST_THRESHOLD = 2000;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.info("🟢 PerformanceMonitoringFilter initialized");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String method = httpRequest.getMethod();
        String uri = httpRequest.getRequestURI();
        
        // Bắt đầu đo thời gian
        long startTime = System.currentTimeMillis();

        try {
            // Tiếp tục chuỗi filter
            chain.doFilter(request, response);

        } finally {
            // Tính thời gian xử lý
            long executionTime = System.currentTimeMillis() - startTime;
            int statusCode = httpResponse.getStatus();

            // Log performance
            logPerformance(method, uri, executionTime, statusCode);
        }
    }

    @Override
    public void destroy() {
        logger.info("🔴 PerformanceMonitoringFilter destroyed");
    }

    /**
     * Log performance metrics
     */
    private void logPerformance(String method, String uri, long executionTime, int statusCode) {
        if (executionTime > SLOW_REQUEST_THRESHOLD) {
            logger.warn("═══════════════════════════════════════════════════════════════");
            logger.warn("🐌 SLOW REQUEST DETECTED!");
            logger.warn("├─ Method: {}", method);
            logger.warn("├─ URI: {}", uri);
            logger.warn("├─ Status: {}", statusCode);
            logger.warn("├─ Execution Time: {} ms", executionTime);
            logger.warn("└─ Threshold: {} ms", SLOW_REQUEST_THRESHOLD);
            logger.warn("═══════════════════════════════════════════════════════════════");
        } else {
            logger.info("⚡ Performance: {} {} - {} ms (Status: {})", 
                       method, uri, executionTime, statusCode);
        }
    }
}
