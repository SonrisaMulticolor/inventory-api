package com.inventory.api.java_ocho;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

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

        Consumer<String> imprimir = System.out::println;
        Function<String, Integer> obtenerLongitud = String::length;
        Function<String, Integer> convertirCadena = Integer::parseInt;
        Supplier<ArrayList<String>> crearLista = ArrayList::new;

        imprimir.accept("mensaje de prueba referenciado");

        Integer longitudCadena = obtenerLongitud.apply("unicornio");
        System.out.println("Longitud de unicornio es : " + longitudCadena);

        Integer numeroConvertido = convertirCadena.apply("345");
        System.out.println("345 + 60 es: " + (numeroConvertido + 60));

        List<String> listaCreada = crearLista.get();
        System.out.println(listaCreada);

    }

    public static void usandoStreams(){

        List<Integer> numbers = List.of(
            4, 7, 10, 15, 20, 25, 30, 35, 40
        );

        

    }

    public static void main(String[] args) {

        
        usandoMethodReferences();
        
        
    }
    
}
