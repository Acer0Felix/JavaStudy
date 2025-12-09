/**
 * Ejemplo 1: Expresiones Lambda Básicas
 * Sintaxis y uso básico de lambdas
 */
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Ejemplo01_LambdaBasicas {
    public static void main(String[] args) {
        // Lambda sin parámetros
        Runnable r = () -> System.out.println("Hola desde lambda");
        r.run();
        
        // Lambda con un parámetro
        Consumer<String> imprimir = s -> System.out.println(s);
        imprimir.accept("Hola Mundo");
        
        // Lambda con múltiples parámetros
        Function<Integer, Integer> cuadrado = x -> x * x;
        System.out.println("Cuadrado de 5: " + cuadrado.apply(5));
        
        // Lambda con bloque de código
        Predicate<Integer> esPar = n -> {
            return n % 2 == 0;
        };
        System.out.println("¿10 es par? " + esPar.test(10));
        
        // Referencia a método
        Consumer<String> imprimir2 = System.out::println;
        imprimir2.accept("Usando referencia a método");
    }
}


