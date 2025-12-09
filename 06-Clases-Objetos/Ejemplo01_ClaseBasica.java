/**
 * Ejemplo 1: Clase Básica
 * Definición de una clase simple
 */
class Persona {
    // Atributos
    String nombre;
    int edad;
    
    // Método
    void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}

public class Ejemplo01_ClaseBasica {
    public static void main(String[] args) {
        // Crear objeto (instancia)
        Persona persona1 = new Persona();
        persona1.nombre = "Juan";
        persona1.edad = 25;
        persona1.mostrarInfo();
        
        Persona persona2 = new Persona();
        persona2.nombre = "María";
        persona2.edad = 30;
        persona2.mostrarInfo();
    }
}


