/**
 * Ejemplo 9: Reflexión Avanzada
 * Obtener información detallada de clases
 */
import java.lang.reflect.*;
import java.util.Arrays;

class ClaseCompleja {
    private String campo1;
    public int campo2;
    protected double campo3;
    
    public ClaseCompleja() {}
    
    public ClaseCompleja(String campo1) {
        this.campo1 = campo1;
    }
    
    public void metodoPublico() {}
    private void metodoPrivado() {}
    protected void metodoProtegido() {}
}

public class Ejemplo09_ReflexionAvanzada {
    public static void main(String[] args) {
        Class<?> clase = ClaseCompleja.class;
        
        System.out.println("=== Información de la Clase ===");
        System.out.println("Nombre completo: " + clase.getName());
        System.out.println("Superclase: " + clase.getSuperclass().getName());
        System.out.println("Interfaces: " + Arrays.toString(clase.getInterfaces()));
        System.out.println("Modificadores: " + Modifier.toString(clase.getModifiers()));
        
        System.out.println("\n=== Constructores ===");
        for (Constructor<?> constructor : clase.getConstructors()) {
            System.out.println("  " + constructor);
        }
        
        System.out.println("\n=== Campos ===");
        for (Field campo : clase.getDeclaredFields()) {
            System.out.println("  " + Modifier.toString(campo.getModifiers()) + 
                             " " + campo.getType().getSimpleName() + 
                             " " + campo.getName());
        }
        
        System.out.println("\n=== Métodos ===");
        for (Method metodo : clase.getDeclaredMethods()) {
            System.out.println("  " + Modifier.toString(metodo.getModifiers()) + 
                             " " + metodo.getReturnType().getSimpleName() + 
                             " " + metodo.getName());
        }
    }
}


