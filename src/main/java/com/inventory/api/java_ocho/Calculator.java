package com.inventory.api.java_ocho;

@FunctionalInterface
public interface Calculator {

    int calculate(int a, int b);

    default void printDescription(){
        System.out.println("Mathematical operation");
    }
    
}
