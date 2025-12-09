/**
 * Ejemplo 9: Queue (Cola)
 * Estructura FIFO (First In, First Out)
 */
import java.util.LinkedList;
import java.util.Queue;

public class Ejemplo09_Queue {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();
        
        // Agregar elementos (offer)
        cola.offer("Primero");
        cola.offer("Segundo");
        cola.offer("Tercero");
        cola.offer("Cuarto");
        
        System.out.println("Cola: " + cola);
        System.out.println("Tamaño: " + cola.size());
        
        // Ver primer elemento sin eliminarlo (peek)
        System.out.println("Primer elemento: " + cola.peek());
        
        // Eliminar y obtener primer elemento (poll)
        String elemento = cola.poll();
        System.out.println("Elemento eliminado: " + elemento);
        System.out.println("Cola después de poll: " + cola);
        
        // Verificar si está vacía
        System.out.println("¿Está vacía? " + cola.isEmpty());
        
        // Procesar toda la cola
        System.out.println("\nProcesando cola:");
        while (!cola.isEmpty()) {
            System.out.println("Procesando: " + cola.poll());
        }
        
        // Simulación de cola de impresión
        Queue<String> impresion = new LinkedList<>();
        impresion.offer("Documento1.pdf");
        impresion.offer("Documento2.pdf");
        impresion.offer("Documento3.pdf");
        
        System.out.println("\nCola de impresión:");
        int numero = 1;
        while (!impresion.isEmpty()) {
            System.out.println("Imprimiendo #" + numero + ": " + impresion.poll());
            numero++;
        }
    }
}


