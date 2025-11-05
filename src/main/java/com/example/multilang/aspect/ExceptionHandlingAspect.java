package com.example.multilang.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Exception Handling Aspect
 * Xử lý và ghi log tất cả các exception xảy ra trong ứng dụng
 * Centralized exception handling
 */
@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    /**
     * Bắt tất cả exception trong Controller layer
     */
    @AfterThrowing(
            pointcut = "execution(* com.example.multilang.controller..*(..))",
            throwing = "exception"
    )
    public void handleControllerException(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.error("════════════════════════════════════════════════════════");
        logger.error("🔴 CONTROLLER EXCEPTION");
        logger.error("Class: {}", className);
        logger.error("Method: {}", methodName);
        logger.error("Exception Type: {}", exception.getClass().getName());
        logger.error("Exception Message: {}", exception.getMessage());
        logger.error("Stack Trace: ", exception);
        logger.error("════════════════════════════════════════════════════════");
    }

    /**
     * Bắt tất cả exception trong Service layer
     */
    @AfterThrowing(
            pointcut = "execution(* com.example.multilang.service..*(..))",
            throwing = "exception"
    )
    public void handleServiceException(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.error("════════════════════════════════════════════════════════");
        logger.error("🔴 SERVICE EXCEPTION");
        logger.error("Class: {}", className);
        logger.error("Method: {}", methodName);
        logger.error("Exception Type: {}", exception.getClass().getName());
        logger.error("Exception Message: {}", exception.getMessage());
        logger.error("Stack Trace: ", exception);
        logger.error("════════════════════════════════════════════════════════");
    }

    /**
     * Bắt tất cả exception trong Repository layer
     */
    @AfterThrowing(
            pointcut = "execution(* com.example.multilang.repository..*(..))",
            throwing = "exception"
    )
    public void handleRepositoryException(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.error("════════════════════════════════════════════════════════");
        logger.error("🔴 REPOSITORY EXCEPTION");
        logger.error("Class: {}", className);
        logger.error("Method: {}", methodName);
        logger.error("Exception Type: {}", exception.getClass().getName());
        logger.error("Exception Message: {}", exception.getMessage());
        logger.error("Stack Trace: ", exception);
        logger.error("════════════════════════════════════════════════════════");
    }
}
