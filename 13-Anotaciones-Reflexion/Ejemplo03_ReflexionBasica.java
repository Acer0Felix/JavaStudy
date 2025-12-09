/**
 * Ejemplo 3: Reflexión Básica
 * Obtener información de clases en tiempo de ejecución
 */
import java.lang.reflect.Method;
import java.lang.reflect.Field;

class Persona {
    private String nombre;
    public int edad;
    
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
}

public class Ejemplo03_ReflexionBasica {
    public static void main(String[] args) {
        Class<?> clase = Persona.class;
        
        System.out.println("Nombre de la clase: " + clase.getName());
        System.out.println("Nombre simple: " + clase.getSimpleName());
        
        // Obtener métodos
        System.out.println("\nMétodos:");
        for (Method metodo : clase.getDeclaredMethods()) {
            System.out.println("  - " + metodo.getName());
        }
        
        // Obtener campos
        System.out.println("\nCampos:");
        for (Field campo : clase.getDeclaredFields()) {
            System.out.println("  - " + campo.getName() + " (" + campo.getType() + ")");
        }
    }
}


