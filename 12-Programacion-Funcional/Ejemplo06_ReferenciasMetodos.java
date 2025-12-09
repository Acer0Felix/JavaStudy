/**
 * Ejemplo 6: Referencias a Métodos
 * Sintaxis abreviada para lambdas
 */
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class Ejemplo06_ReferenciasMetodos {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Luis", "María");
        
        // Referencia a método estático
        nombres.forEach(System.out::println);
        
        // Referencia a método de instancia
        String texto = "Hola Mundo";
        Consumer<String> imprimir = System.out::println;
        imprimir.accept(texto);
        
        // Referencia a constructor
        Function<String, StringBuilder> constructor = StringBuilder::new;
        StringBuilder sb = constructor.apply("Test");
        
        // Referencia a método de instancia de objeto arbitrario
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
        numeros.stream()
            .map(String::valueOf)
            .forEach(System.out::println);
    }
}


