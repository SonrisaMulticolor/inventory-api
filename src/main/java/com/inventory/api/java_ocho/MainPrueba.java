package com.inventory.api.java_ocho;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.inventory.api.entity.Product;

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

        List<Integer> evenNumbers = numbers
                                        .stream()
                                        .filter(number -> number % 2 == 0)
                                        .toList();
        System.out.println(evenNumbers);

        List<Integer> numbersByTwo = numbers
                                        .stream()
                                        .map(number -> number * 2)
                                        .toList();

        System.out.println(numbersByTwo);

        List<Integer> gt15toSquare = numbers
                                        .stream()
                                        .filter(number -> number > 15)
                                        .map(number -> number * number)
                                        .toList();

        System.out.println(gt15toSquare);

    }

    public static void usandoMasOperadores(){

        List<Integer> numbers = List.of(
            12, 5, 8, 12, 20, 3, 8, 15, 25, 5
        );

        List<Integer> sortedNumbers = numbers.stream()
                                        .sorted()
                                        .toList();

        System.out.println(sortedNumbers);

        List<Integer> uniqueNumbers = numbers.stream()
                                        .distinct()
                                        .toList();

        System.out.println(uniqueNumbers);

        List<Integer> reverseNumbers = numbers.stream()
                                            .sorted(Comparator.reverseOrder())
                                            .toList();

        System.out.println(reverseNumbers);

        numbers.stream()
                .filter(number -> number > 10)
                .forEach(System.out::println);

        List<Integer> uniqueGreaterThanTen = numbers.stream()
                                                .distinct()
                                                .filter(number -> number > 10)
                                                .sorted()
                                                .toList();

        System.out.println(uniqueGreaterThanTen);

    }

    public static void usandoReduce(){

        List<Integer> numbers = List.of(
            10, 20, 30, 40, 50
        );

        int sumatoria = numbers.stream()
                            .reduce(0, (a, b) -> a + b);

        System.out.println(sumatoria);

        
        int producto = numbers.stream()
                            .reduce(1, (a, b) -> a * b);

        System.out.println(producto);

        int sumatoriaMayorVeinte = numbers.stream()
                                    .filter(number -> number > 20)
                                    .reduce(0, (a, b) -> a + b);

        System.out.println(sumatoriaMayorVeinte);

    }

    public static void usandoCollectors(){

        List<Integer> numbers = List.of(
            5, 10, 15, 20, 25, 30, 35, 40
        );

        List<String> names = List.of(
            "Ana", "Luis", "Pedro", "Ana", "María"
        );

        Set<Integer> uniqueNumbers = numbers.stream()
                                        .collect(Collectors.toSet());

        System.out.println(uniqueNumbers);

        String joinedNames = names.stream()
                                .collect(Collectors.joining(" - "));

        System.out.println(joinedNames);
                                
        long greatherThanTwenty = numbers.stream()
                                    .filter(number -> number > 20)
                                    .collect(Collectors.counting());

        System.out.println(greatherThanTwenty);

    }

    public static void usandoGroupingYPartitioning(){

        List<Product> products = List.of(
            new Product("Laptop", "ELEC-001", new BigDecimal("15000"), 5),
            new Product("Mouse", "ELEC-002", new BigDecimal("500"), 20),
            new Product("Keyboard", "ELEC-003", new BigDecimal("1200"), 10),
            new Product("Desk", "FURN-001", new BigDecimal("3500"), 3),
            new Product("Chair", "FURN-002", new BigDecimal("2500"), 8),
            new Product("Monitor", "ELEC-004", new BigDecimal("4000"), 15)
        );

        Map<String, List<Product>> groupedProducts = products.stream()
                                                            .collect(Collectors.groupingBy(
                                                                product -> product.getSku().substring(0, 4)
                                                            ));

        System.out.println(groupedProducts);

        Map<Boolean, List<Product>> partitionedProducts = products.stream()
                                                            .collect(Collectors.partitioningBy(
                                                                product -> product.getStock() < 10
                                                            ));

        System.out.println(partitionedProducts);


        products.stream()
                .collect(Collectors.groupingBy(
                    product -> product.getSku().substring(0, 4)
                ))
                .forEach((sku, _products) -> {
                    System.out.println(sku);
                    _products.forEach(_product -> {
                        System.out.println(_product.getName());
                    });
                });

    }

    public static void main(String[] args) {

        
        usandoGroupingYPartitioning();
        
        
    }
    
}
