package com.example.multilang.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Performance Monitoring Aspect
 * Giám sát và đo thời gian thực thi của các method
 * Cảnh báo nếu method thực thi quá lâu
 */
@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);
    
    // Ngưỡng cảnh báo: 1000ms = 1 giây
    private static final long SLOW_METHOD_THRESHOLD = 1000;

    /**
     * Pointcut cho tất cả các phương thức trong service layer
     */
    @Pointcut("execution(* com.example.multilang.service..*(..))")
    public void serviceLayerMethods() {}

    /**
     * Pointcut cho tất cả các phương thức trong repository layer
     */
    @Pointcut("execution(* com.example.multilang.repository..*(..))")
    public void repositoryLayerMethods() {}

    /**
     * Monitor performance của Service methods
     */
    @Around("serviceLayerMethods()")
    public Object monitorServicePerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        return monitorMethodPerformance(joinPoint, "SERVICE");
    }

    /**
     * Monitor performance của Repository methods
     */
    @Around("repositoryLayerMethods()")
    public Object monitorRepositoryPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        return monitorMethodPerformance(joinPoint, "REPOSITORY");
    }

    /**
     * Logic chung để monitor performance
     */
    private Object monitorMethodPerformance(ProceedingJoinPoint joinPoint, String layer) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        // Bắt đầu đo thời gian
        long startTime = System.currentTimeMillis();
        
        Object result = null;
        boolean hasError = false;
        
        try {
            // Thực thi method
            result = joinPoint.proceed();
            return result;
            
        } catch (Throwable ex) {
            hasError = true;
            throw ex;
            
        } finally {
            // Kết thúc đo thời gian
            long executionTime = System.currentTimeMillis() - startTime;
            
            // Log performance
            logPerformance(layer, className, methodName, executionTime, hasError);
        }
    }

    /**
     * Log thông tin performance
     */
    private void logPerformance(String layer, String className, String methodName, 
                                long executionTime, boolean hasError) {
        
        if (hasError) {
            logger.warn("⚠️ [{}] {}.{} - FAILED after {} ms", 
                       layer, className, methodName, executionTime);
        } else if (executionTime > SLOW_METHOD_THRESHOLD) {
            logger.warn("🐌 [{}] {}.{} - SLOW EXECUTION: {} ms (threshold: {} ms)", 
                       layer, className, methodName, executionTime, SLOW_METHOD_THRESHOLD);
        } else {
            logger.info("⚡ [{}] {}.{} - Completed in {} ms", 
                       layer, className, methodName, executionTime);
        }
    }
}
