/**
 * Ejemplo 3: ArrayList
 * Lista dinámica que puede crecer o reducirse
 */
import java.util.ArrayList;

public class Ejemplo03_ArrayList {
    public static void main(String[] args) {
        // Crear ArrayList
        ArrayList<String> nombres = new ArrayList<>();
        
        // Agregar elementos
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("María");
        nombres.add("Pedro");
        
        System.out.println("Lista inicial: " + nombres);
        System.out.println("Tamaño: " + nombres.size());
        
        // Acceder a elementos
        System.out.println("Primer elemento: " + nombres.get(0));
        
        // Modificar elemento
        nombres.set(1, "Luis Alberto");
        System.out.println("Después de modificar: " + nombres);
        
        // Insertar en posición específica
        nombres.add(2, "Sofía");
        System.out.println("Después de insertar: " + nombres);
        
        // Eliminar elemento
        nombres.remove("Pedro");
        System.out.println("Después de eliminar: " + nombres);
        
        // Verificar si contiene elemento
        System.out.println("¿Contiene 'Ana'? " + nombres.contains("Ana"));
        
        // Recorrer con enhanced for
        System.out.println("\nRecorriendo lista:");
        for (String nombre : nombres) {
            System.out.println("- " + nombre);
        }
    }
}


