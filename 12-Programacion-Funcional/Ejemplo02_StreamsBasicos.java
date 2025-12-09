/**
 * Ejemplo 2: Streams Básicos
 * Operaciones con Streams
 */
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ejemplo02_StreamsBasicos {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filtrar números pares
        List<Integer> pares = numeros.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Pares: " + pares);
        
        // Mapear (transformar)
        List<Integer> cuadrados = numeros.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Cuadrados: " + cuadrados);
        
        // Reducir (sumar)
        int suma = numeros.stream()
            .reduce(0, (a, b) -> a + b);
        System.out.println("Suma: " + suma);
        
        // Operaciones encadenadas
        int sumaPares = numeros.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .reduce(0, Integer::sum);
        System.out.println("Suma de pares duplicados: " + sumaPares);
    }
}


