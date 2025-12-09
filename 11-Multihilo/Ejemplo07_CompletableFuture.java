/**
 * Ejemplo 7: CompletableFuture
 * Programación asíncrona (Java 8+)
 */
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Ejemplo07_CompletableFuture {
    public static void main(String[] args) {
        // Tarea asíncrona simple
        CompletableFuture<String> futuro = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "Resultado de tarea asíncrona";
        });
        
        // Obtener resultado
        try {
            String resultado = futuro.get();
            System.out.println(resultado);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        
        // Encadenar tareas
        CompletableFuture.supplyAsync(() -> "Hola")
            .thenApply(s -> s + " Mundo")
            .thenAccept(System.out::println);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


