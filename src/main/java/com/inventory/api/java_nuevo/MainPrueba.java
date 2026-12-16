package com.inventory.api.java_nuevo;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class MainPrueba {

    /*
        Predicate<T> - recibe T y regresa un booleano
        Function<T,R> - recibe T y regresa R
        Consumer<T> - recibe T y no regresa nada 
        Supplier<T> - retorna T
    
    */

    public static void usandoOtraClase(){
        Calculator calculator = new Addition();

        int result = calculator.calculate(4, 5);
        System.out.println(result);
    }

    public static void usandoLambdas(){

        Calculator suma = (a, b) -> a + b;
        Calculator resta = (a, b) -> a - b;
        Calculator multiplicacion = (a, b) -> a * b;

        System.out.println("Suma: " +  suma.calculate(20, 5));
        System.out.println("Resta: " +  resta.calculate(20, 5));
        System.out.println("Multiplicacion: " +  multiplicacion.calculate(20, 5));

    }

    public static void interfacesGenericas(){

        Predicate<Integer> esPar = (a) -> (a % 2) == 0;

        Function<String, Integer> obtenerLongitud = (x) -> x.length();

        Consumer<String> imprimirMensaje = (x) -> System.out.println(x);

        System.out.println("Es par: " + esPar.test(8));
        System.out.println("Longitud: " + obtenerLongitud.apply("manzana"));
        imprimirMensaje.accept("Elefantes rosados");

    }

    public static void usandoMethodReferences(){

        System.out.println("prueba");

    }

    public static void main(String[] args) {

        
        interfacesGenericas();
        
        
    }
    
}
