package com.example.multilang.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom Annotation để đánh dấu method cần track performance
 * Sử dụng với AOP để tự động log thời gian thực thi
 * 
 * Ví dụ:
 * @TrackExecutionTime
 * public void myMethod() {
 *     // ...
 * }
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TrackExecutionTime {
    
    /**
     * Tên operation để hiển thị trong log
     * Default: tên method
     */
    String operation() default "";
    
    /**
     * Ngưỡng cảnh báo (milliseconds)
     * Default: 1000ms
     */
    long thresholdMs() default 1000;
}
