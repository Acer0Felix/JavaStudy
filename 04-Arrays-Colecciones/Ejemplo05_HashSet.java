/**
 * Ejemplo 5: HashSet
 * Colección que no permite duplicados y no mantiene orden
 */
import java.util.HashSet;

public class Ejemplo05_HashSet {
    public static void main(String[] args) {
        HashSet<String> conjunto = new HashSet<>();
        
        // Agregar elementos
        conjunto.add("Manzana");
        conjunto.add("Banana");
        conjunto.add("Naranja");
        conjunto.add("Manzana"); // Duplicado, no se agregará
        
        System.out.println("Conjunto: " + conjunto);
        System.out.println("Tamaño: " + conjunto.size());
        
        // Verificar si contiene elemento
        System.out.println("¿Contiene 'Banana'? " + conjunto.contains("Banana"));
        
        // Eliminar elemento
        conjunto.remove("Naranja");
        System.out.println("Después de eliminar: " + conjunto);
        
        // Recorrer conjunto
        System.out.println("\nElementos del conjunto:");
        for (String fruta : conjunto) {
            System.out.println("- " + fruta);
        }
        
        // HashSet con números
        HashSet<Integer> numeros = new HashSet<>();
        numeros.add(5);
        numeros.add(2);
        numeros.add(8);
        numeros.add(1);
        
        System.out.println("\nNúmeros (sin orden específico): " + numeros);
    }
}


