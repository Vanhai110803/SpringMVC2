package com.example.multilang.aspect;

import com.example.multilang.annotation.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * Custom Annotation Aspect
 * Xử lý các method được đánh dấu bằng @TrackExecutionTime
 */
@Aspect
@Component
public class CustomAnnotationAspect {

    private static final Logger logger = LoggerFactory.getLogger(CustomAnnotationAspect.class);

    /**
     * Intercept các method có annotation @TrackExecutionTime
     */
    @Around("@annotation(com.example.multilang.annotation.TrackExecutionTime)")
    public Object trackExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        
        // Lấy annotation
        TrackExecutionTime annotation = method.getAnnotation(TrackExecutionTime.class);
        
        String operation = annotation.operation().isEmpty() 
                ? method.getName() 
                : annotation.operation();
        long threshold = annotation.thresholdMs();
        
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        logger.info("⏱️ Starting tracked operation: {}.{}", className, operation);
        
        long startTime = System.currentTimeMillis();
        Object result = null;
        
        try {
            result = joinPoint.proceed();
            return result;
            
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            
            if (executionTime > threshold) {
                logger.warn("🐌 SLOW OPERATION: {}.{} took {} ms (threshold: {} ms)", 
                           className, operation, executionTime, threshold);
            } else {
                logger.info("⚡ FAST OPERATION: {}.{} took {} ms", 
                           className, operation, executionTime);
            }
        }
    }
}
