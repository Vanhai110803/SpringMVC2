package com.example.multilang.config;

import com.example.multilang.filter.AuthenticationFilter;
import com.example.multilang.filter.PerformanceMonitoringFilter;
import com.example.multilang.filter.RequestLoggingFilter;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import jakarta.servlet.Filter;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    /**
     * Root Config (Service, Repository, JPA, Security, ...)
     */
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[] { RootConfig.class };
//        return null;
    }

    /**
     * Web Config (Controller, ViewResolver, i18n, ...)
     */
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[] { WebConfig.class };
    }

    /**
     * DispatcherServlet mapping (đường dẫn gốc)
     */
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }

    /**
     * Thêm filter cho toàn bộ request
     * Thứ tự filter quan trọng:
     * 1. CharacterEncodingFilter - UTF-8 encoding
     * 2. RequestLoggingFilter - Log request info
     * 3. PerformanceMonitoringFilter - Monitor performance
     * 4. AuthenticationFilter - Security check
     */
    @Override
    protected Filter[] getServletFilters() {
        // UTF-8 Encoding Filter
        CharacterEncodingFilter encodingFilter = new CharacterEncodingFilter();
        encodingFilter.setEncoding("UTF-8");
        encodingFilter.setForceEncoding(true);
        
        // Request Logging Filter
        RequestLoggingFilter loggingFilter = new RequestLoggingFilter();
        
        // Performance Monitoring Filter
        PerformanceMonitoringFilter performanceFilter = new PerformanceMonitoringFilter();
        
        // Authentication Filter
        AuthenticationFilter authFilter = new AuthenticationFilter();
        
        return new Filter[] { 
            encodingFilter, 
            loggingFilter, 
            performanceFilter, 
            authFilter 
        };
    }
}
