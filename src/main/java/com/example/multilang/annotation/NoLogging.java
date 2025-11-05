package com.example.multilang.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom Annotation để bỏ qua logging
 * Sử dụng khi không muốn log một method cụ thể
 * 
 * Ví dụ:
 * @NoLogging
 * public void internalMethod() {
 *     // Method này sẽ không bị log bởi LoggingAspect
 * }
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface NoLogging {
}
