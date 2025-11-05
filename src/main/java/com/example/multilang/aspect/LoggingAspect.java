package com.example.multilang.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Logging Aspect - Ghi log cho các phương thức trong Controller và Service
 * Sử dụng AOP để tách biệt logic logging khỏi business logic
 */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    /**
     * Pointcut cho tất cả các phương thức trong package controller
     */
    @Pointcut("execution(* com.example.multilang.controller..*(..))")
    public void controllerPointcut() {}

    /**
     * Pointcut cho tất cả các phương thức trong package service
     */
    @Pointcut("execution(* com.example.multilang.service..*(..))")
    public void servicePointcut() {}

    /**
     * Before Advice - Chạy trước khi method được gọi
     * Log thông tin về method và parameters
     */
    @Before("controllerPointcut() || servicePointcut()")
    public void logBefore(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        logger.info("╔═══════════════════════════════════════════════════════");
        logger.info("║ [BEFORE] {}.{}", className, methodName);
        if (args != null && args.length > 0) {
            logger.info("║ Arguments: {}", Arrays.toString(args));
        }
        logger.info("╚═══════════════════════════════════════════════════════");
    }

    /**
     * AfterReturning Advice - Chạy sau khi method thực thi thành công
     * Log giá trị trả về
     */
    @AfterReturning(
            pointcut = "controllerPointcut() || servicePointcut()",
            returning = "result"
    )
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.info("╔═══════════════════════════════════════════════════════");
        logger.info("║ [AFTER RETURNING] {}.{}", className, methodName);
        logger.info("║ Return Value: {}", result);
        logger.info("╚═══════════════════════════════════════════════════════");
    }

    /**
     * AfterThrowing Advice - Chạy khi method throw exception
     * Log thông tin exception
     */
    @AfterThrowing(
            pointcut = "controllerPointcut() || servicePointcut()",
            throwing = "exception"
    )
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.error("╔═══════════════════════════════════════════════════════");
        logger.error("║ [EXCEPTION] {}.{}", className, methodName);
        logger.error("║ Exception Type: {}", exception.getClass().getName());
        logger.error("║ Exception Message: {}", exception.getMessage());
        logger.error("╚═══════════════════════════════════════════════════════");
    }

    /**
     * After Advice - Chạy sau khi method kết thúc (dù có lỗi hay không)
     */
    @After("controllerPointcut() || servicePointcut()")
    public void logAfter(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.info("║ [AFTER] {}.{} - Completed", className, methodName);
    }

    /**
     * Around Advice - Bao quanh method execution
     * Có thể can thiệp trước và sau khi method chạy
     * Đo thời gian thực thi
     */
    @Around("servicePointcut()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.info("╔═══════════════════════════════════════════════════════");
        logger.info("║ [AROUND - START] {}.{}", className, methodName);
        
        long startTime = System.currentTimeMillis();
        
        Object result = null;
        try {
            // Thực thi method gốc
            result = joinPoint.proceed();
            
            long executionTime = System.currentTimeMillis() - startTime;
            logger.info("║ [AROUND - END] {}.{}", className, methodName);
            logger.info("║ Execution Time: {} ms", executionTime);
            
        } catch (Throwable ex) {
            long executionTime = System.currentTimeMillis() - startTime;
            logger.error("║ [AROUND - ERROR] {}.{}", className, methodName);
            logger.error("║ Execution Time before error: {} ms", executionTime);
            throw ex;
        } finally {
            logger.info("╚═══════════════════════════════════════════════════════");
        }
        
        return result;
    }
}
