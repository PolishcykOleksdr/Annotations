package com.oleksdr;

import java.util.StringJoiner;

/**
 * author: user,
 * date: 06.03.2026
 */
public class ArrayUtils {
    @MethodInfo(
            methodName = "printArray",
            returnType = "void",
            description = "this method prints any array"
    )
    @Author(firstName = "User", lastName = "Cool")
    public <T> void printArray(T[] array){
        StringJoiner sj = new StringJoiner(", ", "{ ", " }");
        for (T t : array) {
            sj.add(t.toString());
        }
        System.out.println(sj);
    }

    @MethodInfo(
            methodName = "isEmpty",
            returnType = "boolean",
            description = "this method checks if array is empty"
    )
    @Author()
    public <T> boolean isEmpty(T[] array){
        return array.length < 1;
    }
}
