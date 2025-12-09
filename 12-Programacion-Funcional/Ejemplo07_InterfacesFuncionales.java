/**
 * Ejemplo 7: Interfaces Funcionales Comunes
 * Predicate, Function, Consumer, Supplier
 */
import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Ejemplo07_InterfacesFuncionales {
    public static void main(String[] args) {
        // Predicate: recibe un valor, retorna boolean
        Predicate<Integer> esPositivo = n -> n > 0;
        System.out.println("¿5 es positivo? " + esPositivo.test(5));
        
        // Function: recibe un valor, retorna otro
        Function<String, Integer> longitud = String::length;
        System.out.println("Longitud de 'Hola': " + longitud.apply("Hola"));
        
        // Consumer: recibe un valor, no retorna nada
        Consumer<String> imprimir = System.out::println;
        imprimir.accept("Hola desde Consumer");
        
        // Supplier: no recibe nada, retorna un valor
        Supplier<String> proveedor = () -> "Valor generado";
        System.out.println(proveedor.get());
        
        // BiFunction: recibe dos valores, retorna uno
        BiFunction<Integer, Integer, Integer> sumar = (a, b) -> a + b;
        System.out.println("Suma: " + sumar.apply(5, 3));
        
        // UnaryOperator: recibe y retorna el mismo tipo
        UnaryOperator<Integer> duplicar = n -> n * 2;
        System.out.println("Duplicado de 5: " + duplicar.apply(5));
    }
}


