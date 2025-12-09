/**
 * Ejemplo 1: Métodos Básicos
 * Declaración y llamada de métodos
 */
public class Ejemplo01_MetodosBasicos {
    // Método sin parámetros ni retorno
    static void saludar() {
        System.out.println("¡Hola desde el método!");
    }
    
    // Método con parámetros
    static void saludarConNombre(String nombre) {
        System.out.println("¡Hola, " + nombre + "!");
    }
    
    // Método con retorno
    static int sumar(int a, int b) {
        return a + b;
    }
    
    public static void main(String[] args) {
        // Llamar métodos
        saludar();
        saludarConNombre("Juan");
        
        int resultado = sumar(5, 3);
        System.out.println("Suma: " + resultado);
    }
}


