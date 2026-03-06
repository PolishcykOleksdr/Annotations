package com.oleksdr;

import com.sun.tools.javac.Main;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/**
 * Hello world!
 */
public class Reflection {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("com.oleksdr.ArrayUtils");
        Method[] methods = clazz.getMethods();

        for (Method method : methods) {
            printMethodAnnotationsInfo(method);
        }
        System.out.println("--------------");
    }

    private static void printMethodAnnotationsInfo(Method method){
        printIfHasMethodInfo(method);
        printIfHasAuthor(method);
    }

    private static void printIfHasMethodInfo(Method method){
        if(method.isAnnotationPresent(MethodInfo.class)){
            System.out.println("--------------");
            System.out.println("Method Info");
            System.out.printf(
                    "Method name: %s%n",
                    Objects.requireNonNull(
                            method.getAnnotation(MethodInfo.class)
                    ).methodName()
            );
            System.out.printf(
                    "Return type: %s%n",
                    Objects.requireNonNull(
                            method.getAnnotation(MethodInfo.class)
                    ).returnType()
            );
            System.out.printf(
                    "Description: %s%n",
                    Objects.requireNonNull(
                            method.getAnnotation(MethodInfo.class)
                    ).description()
            );
        }
    }
    private static void printIfHasAuthor(Method method){
        if(method.isAnnotationPresent(Author.class)){
            System.out.println("Author");

            System.out.printf(
                    "First name: %s%n",
                    Objects.requireNonNull(
                            method.getAnnotation(Author.class)
                    ).firstName()
            );

            System.out.printf(
                    "Last name: %s%n",
                    Objects.requireNonNull(
                            method.getAnnotation(Author.class)
                    ).lastName()
            );
        }
    }
}
