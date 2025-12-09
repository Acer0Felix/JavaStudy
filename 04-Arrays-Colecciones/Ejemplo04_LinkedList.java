/**
 * Ejemplo 4: LinkedList
 * Lista enlazada, eficiente para inserción/eliminación
 */
import java.util.LinkedList;

public class Ejemplo04_LinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> numeros = new LinkedList<>();
        
        // Agregar al final
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        
        System.out.println("Lista: " + numeros);
        
        // Agregar al inicio
        numeros.addFirst(5);
        System.out.println("Después de addFirst(5): " + numeros);
        
        // Agregar al final
        numeros.addLast(40);
        System.out.println("Después de addLast(40): " + numeros);
        
        // Obtener primer y último elemento
        System.out.println("Primer elemento: " + numeros.getFirst());
        System.out.println("Último elemento: " + numeros.getLast());
        
        // Eliminar primer y último
        numeros.removeFirst();
        numeros.removeLast();
        System.out.println("Después de eliminar primero y último: " + numeros);
        
        // Usar como cola (FIFO)
        LinkedList<String> cola = new LinkedList<>();
        cola.offer("Primero");
        cola.offer("Segundo");
        cola.offer("Tercero");
        
        System.out.println("\nCola: " + cola);
        System.out.println("Siguiente en cola: " + cola.poll());
        System.out.println("Cola después de poll: " + cola);
    }
}


