/**
 * Ejemplo 6: try-with-resources
 * Manejo automático de recursos (Java 7+)
 */
import java.io.FileWriter;
import java.io.IOException;

class Recurso implements AutoCloseable {
    private String nombre;
    
    Recurso(String nombre) {
        this.nombre = nombre;
        System.out.println("Recurso " + nombre + " abierto");
    }
    
    void usar() {
        System.out.println("Usando recurso " + nombre);
    }
    
    @Override
    public void close() throws Exception {
        System.out.println("Recurso " + nombre + " cerrado");
    }
}

public class Ejemplo06_TryWithResources {
    public static void main(String[] args) {
        // try-with-resources cierra automáticamente
        try (Recurso recurso = new Recurso("Archivo1")) {
            recurso.usar();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        // El recurso se cierra automáticamente aquí
        
        // Múltiples recursos
        try (Recurso r1 = new Recurso("R1");
             Recurso r2 = new Recurso("R2")) {
            r1.usar();
            r2.usar();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


