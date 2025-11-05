package com.example.multilang.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Request Logging Filter
 * Ghi log thông tin về mỗi HTTP request
 * - URL, Method, Parameters
 * - IP Address, User Agent
 * - Thời gian xử lý request
 */
public class RequestLoggingFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.info("🟢 RequestLoggingFilter initialized");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Thông tin request
        String method = httpRequest.getMethod();
        String uri = httpRequest.getRequestURI();
        String queryString = httpRequest.getQueryString();
        String clientIP = getClientIP(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");
        String timestamp = LocalDateTime.now().format(formatter);

        // Tạo request ID để track
        String requestId = generateRequestId();
        httpRequest.setAttribute("requestId", requestId);

        // Log thông tin request
        logger.info("═══════════════════════════════════════════════════════════════");
        logger.info("🌐 INCOMING REQUEST [{}]", requestId);
        logger.info("├─ Timestamp: {}", timestamp);
        logger.info("├─ Method: {}", method);
        logger.info("├─ URI: {}", uri);
        if (queryString != null) {
            logger.info("├─ Query: {}", queryString);
        }
        logger.info("├─ Client IP: {}", clientIP);
        logger.info("├─ User-Agent: {}", userAgent);
        logger.info("═══════════════════════════════════════════════════════════════");

        long startTime = System.currentTimeMillis();

        try {
            // Tiếp tục chuỗi filter
            chain.doFilter(request, response);

        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            int statusCode = httpResponse.getStatus();

            // Log response
            logger.info("═══════════════════════════════════════════════════════════════");
            logger.info("📤 OUTGOING RESPONSE [{}]", requestId);
            logger.info("├─ Status: {}", statusCode);
            logger.info("├─ Execution Time: {} ms", executionTime);
            logger.info("└─ {}", getStatusMessage(statusCode));
            logger.info("═══════════════════════════════════════════════════════════════");
        }
    }

    @Override
    public void destroy() {
        logger.info("🔴 RequestLoggingFilter destroyed");
    }

    /**
     * Lấy IP thực của client (xử lý trường hợp có proxy)
     */
    private String getClientIP(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }

    /**
     * Generate unique request ID
     */
    private String generateRequestId() {
        return "REQ-" + System.currentTimeMillis() + "-" + Thread.currentThread().threadId();
    }

    /**
     * Get status message
     */
    private String getStatusMessage(int statusCode) {
        if (statusCode >= 200 && statusCode < 300) {
            return "✅ SUCCESS";
        } else if (statusCode >= 300 && statusCode < 400) {
            return "🔄 REDIRECT";
        } else if (statusCode >= 400 && statusCode < 500) {
            return "⚠️ CLIENT ERROR";
        } else if (statusCode >= 500) {
            return "🔴 SERVER ERROR";
        }
        return "❓ UNKNOWN";
    }
}
