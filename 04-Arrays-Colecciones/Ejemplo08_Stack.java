/**
 * Ejemplo 8: Stack (Pila)
 * Estructura LIFO (Last In, First Out)
 */
import java.util.Stack;

public class Ejemplo08_Stack {
    public static void main(String[] args) {
        Stack<String> pila = new Stack<>();
        
        // Agregar elementos (push)
        pila.push("Primero");
        pila.push("Segundo");
        pila.push("Tercero");
        pila.push("Cuarto");
        
        System.out.println("Pila: " + pila);
        System.out.println("Tamaño: " + pila.size());
        
        // Ver elemento superior sin eliminarlo (peek)
        System.out.println("Elemento superior: " + pila.peek());
        
        // Eliminar elemento superior (pop)
        String elemento = pila.pop();
        System.out.println("Elemento eliminado: " + elemento);
        System.out.println("Pila después de pop: " + pila);
        
        // Verificar si está vacía
        System.out.println("¿Está vacía? " + pila.empty());
        
        // Buscar elemento
        int posicion = pila.search("Segundo");
        System.out.println("Posición de 'Segundo' desde arriba: " + posicion);
        
        // Vaciar pila
        System.out.println("\nVaciar pila:");
        while (!pila.empty()) {
            System.out.println("Eliminando: " + pila.pop());
        }
        System.out.println("Pila vacía: " + pila.empty());
    }
}


