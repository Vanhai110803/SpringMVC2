package com.example.multilang.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Authentication Filter
 * Kiểm tra xác thực người dùng trước khi cho phép truy cập
 * Có thể mở rộng để implement JWT, OAuth, etc.
 * 
 * Hiện tại: Simple authentication demo
 * - Cho phép truy cập public pages
 * - Các trang khác yêu cầu authentication (demo purpose)
 */
public class AuthenticationFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(AuthenticationFilter.class);

    // Các URL không cần authentication
    private static final List<String> PUBLIC_URLS = Arrays.asList(
            "/",
            "/products",
            "/products/detail",
            "/resources",
            "/css",
            "/js",
            "/images"
    );

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.info("🟢 AuthenticationFilter initialized");
        logger.info("Public URLs: {}", PUBLIC_URLS);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;

        String uri = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();

        // Loại bỏ context path
        String path = uri.substring(contextPath.length());

        // Kiểm tra xem có phải public URL không
        if (isPublicUrl(path)) {
            logger.debug("✅ Public URL accessed: {}", path);
            chain.doFilter(request, response);
            return;
        }

        // Kiểm tra authentication (demo - luôn cho phép truy cập)
        // Trong thực tế, bạn sẽ kiểm tra session, JWT token, etc.
        HttpSession session = httpRequest.getSession(false);
        
        // Demo: Tạo session nếu chưa có
        if (session == null) {
            session = httpRequest.getSession(true);
            session.setAttribute("user", "guest");
            logger.info("🆕 New session created for guest user");
        }

        String user = (String) session.getAttribute("user");
        
        if (user != null) {
            logger.debug("✅ Authenticated user: {} accessing {}", user, path);
            chain.doFilter(request, response);
        } else {
            // Trong thực tế, redirect đến login page
            logger.warn("⛔ Unauthorized access attempt: {}", path);
            
            // Demo: Cho phép truy cập nhưng log warning
            chain.doFilter(request, response);
            
            // Uncomment để block unauthorized access:
            // httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
        }
    }

    @Override
    public void destroy() {
        logger.info("🔴 AuthenticationFilter destroyed");
    }

    /**
     * Kiểm tra xem URL có phải là public không
     */
    private boolean isPublicUrl(String path) {
        return PUBLIC_URLS.stream().anyMatch(path::startsWith);
    }
}
