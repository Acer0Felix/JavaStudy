/**
 * Ejemplo 9: Streams Infinitos
 * Generar secuencias infinitas
 */
import java.util.stream.Stream;
import java.util.stream.IntStream;

public class Ejemplo09_StreamsInfinitos {
    public static void main(String[] args) {
        // Generar números infinitos
        Stream.iterate(0, n -> n + 2)
            .limit(10)
            .forEach(System.out::println);
        
        System.out.println();
        
        // Generar números aleatorios
        Stream.generate(() -> (int)(Math.random() * 100))
            .limit(5)
            .forEach(System.out::println);
        
        System.out.println();
        
        // Fibonacci infinito
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
            .limit(10)
            .map(f -> f[0])
            .forEach(System.out::println);
    }
}


