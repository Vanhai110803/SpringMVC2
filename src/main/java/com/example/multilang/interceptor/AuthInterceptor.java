package com.example.multilang.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Set;

public class AuthInterceptor implements HandlerInterceptor {

    private final Set<String> allowedRoles;
    private final String loginPath;
    private final String forbiddenPath;

    public AuthInterceptor(Set<String> allowedRoles, String loginPath, String forbiddenPath) {
        this.allowedRoles = allowedRoles;
        this.loginPath = loginPath;
        this.forbiddenPath = forbiddenPath;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Skip static resources
        String uri = request.getRequestURI();
        if (uri.startsWith(request.getContextPath() + "/resources/")) {
            return true;
        }

        Object role = request.getSession().getAttribute("ROLE");
        if (role == null) {
            response.sendRedirect(request.getContextPath() + loginPath);
            return false;
        }
        if (!allowedRoles.contains(role.toString())) {
            response.sendRedirect(request.getContextPath() + forbiddenPath);
            return false;
        }
        return true;
    }
}
