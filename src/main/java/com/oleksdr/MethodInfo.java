package com.oleksdr;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * author: user,
 * date: 06.03.2026
 */

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MethodInfo {
    String methodName() default "unknown";
    String returnType() default "unknown";
    String description() default "no description";
}
