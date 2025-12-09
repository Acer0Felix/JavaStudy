/**
 * Ejemplo 4: Streams Avanzados
 * Operaciones más complejas con Streams
 */
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ejemplo04_StreamsAvanzados {
    public static void main(String[] args) {
        List<String> palabras = Arrays.asList("java", "python", "javascript", "c++", "java");
        
        // Distinct (eliminar duplicados)
        List<String> unicas = palabras.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Únicas: " + unicas);
        
        // Sorted (ordenar)
        List<String> ordenadas = palabras.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Ordenadas: " + ordenadas);
        
        // Limit y Skip
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> primeros3 = numeros.stream()
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Primeros 3: " + primeros3);
        
        // FlatMap
        List<List<Integer>> listas = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5, 6),
            Arrays.asList(7, 8, 9)
        );
        List<Integer> aplanado = listas.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("Aplanado: " + aplanado);
    }
}


