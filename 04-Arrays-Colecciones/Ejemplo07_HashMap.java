/**
 * Ejemplo 7: HashMap
 * Almacena pares clave-valor
 */
import java.util.HashMap;

public class Ejemplo07_HashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> edades = new HashMap<>();
        
        // Agregar elementos
        edades.put("Ana", 25);
        edades.put("Luis", 30);
        edades.put("María", 28);
        edades.put("Pedro", 35);
        
        System.out.println("Mapa de edades: " + edades);
        
        // Obtener valor por clave
        System.out.println("Edad de Ana: " + edades.get("Ana"));
        
        // Verificar si contiene clave
        System.out.println("¿Contiene 'Luis'? " + edades.containsKey("Luis"));
        
        // Verificar si contiene valor
        System.out.println("¿Contiene edad 28? " + edades.containsValue(28));
        
        // Modificar valor
        edades.put("Ana", 26); // Actualiza el valor
        System.out.println("Después de actualizar Ana: " + edades);
        
        // Eliminar elemento
        edades.remove("Pedro");
        System.out.println("Después de eliminar Pedro: " + edades);
        
        // Recorrer mapa
        System.out.println("\nRecorriendo mapa:");
        for (String nombre : edades.keySet()) {
            System.out.println(nombre + " tiene " + edades.get(nombre) + " años");
        }
    }
}


