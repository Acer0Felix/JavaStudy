/**
 * Ejemplo 8: Parallel Streams
 * Procesamiento paralelo de datos
 */
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Ejemplo08_ParallelStreams {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Stream secuencial
        long inicio = System.currentTimeMillis();
        int sumaSecuencial = numeros.stream()
            .mapToInt(n -> {
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                return n * 2;
            })
            .sum();
        long fin = System.currentTimeMillis();
        System.out.println("Suma secuencial: " + sumaSecuencial + 
                         " (tiempo: " + (fin - inicio) + "ms)");
        
        // Parallel stream
        inicio = System.currentTimeMillis();
        int sumaParalela = numeros.parallelStream()
            .mapToInt(n -> {
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                return n * 2;
            })
            .sum();
        fin = System.currentTimeMillis();
        System.out.println("Suma paralela: " + sumaParalela + 
                         " (tiempo: " + (fin - inicio) + "ms)");
    }
}


