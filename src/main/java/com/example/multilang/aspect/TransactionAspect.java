package com.example.multilang.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Transaction Monitoring Aspect
 * Giám sát các transaction trong ứng dụng
 * Log thông tin về transaction lifecycle
 */
@Aspect
@Component
public class TransactionAspect {

    private static final Logger logger = LoggerFactory.getLogger(TransactionAspect.class);

    /**
     * Pointcut cho các method có annotation @Transactional
     */
    @Pointcut("@annotation(org.springframework.transaction.annotation.Transactional)")
    public void transactionalMethods() {}

    /**
     * Pointcut cho các class có annotation @Transactional
     */
    @Pointcut("@within(org.springframework.transaction.annotation.Transactional)")
    public void transactionalClasses() {}

    /**
     * Monitor transaction execution
     */
    @Around("transactionalMethods() || transactionalClasses()")
    public Object monitorTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        logger.info("╔═══════════════════════════════════════════════════════");
        logger.info("║ 💾 TRANSACTION STARTED");
        logger.info("║ Class: {}", className);
        logger.info("║ Method: {}", methodName);
        logger.info("╚═══════════════════════════════════════════════════════");
        
        long startTime = System.currentTimeMillis();
        Object result = null;
        
        try {
            // Execute method
            result = joinPoint.proceed();
            
            long executionTime = System.currentTimeMillis() - startTime;
            
            logger.info("╔═══════════════════════════════════════════════════════");
            logger.info("║ ✅ TRANSACTION COMMITTED");
            logger.info("║ Class: {}", className);
            logger.info("║ Method: {}", methodName);
            logger.info("║ Execution Time: {} ms", executionTime);
            logger.info("╚═══════════════════════════════════════════════════════");
            
            return result;
            
        } catch (Throwable ex) {
            long executionTime = System.currentTimeMillis() - startTime;
            
            logger.error("╔═══════════════════════════════════════════════════════");
            logger.error("║ ❌ TRANSACTION ROLLED BACK");
            logger.error("║ Class: {}", className);
            logger.error("║ Method: {}", methodName);
            logger.error("║ Execution Time: {} ms", executionTime);
            logger.error("║ Exception: {}", ex.getMessage());
            logger.error("╚═══════════════════════════════════════════════════════");
            
            throw ex;
        }
    }
}
