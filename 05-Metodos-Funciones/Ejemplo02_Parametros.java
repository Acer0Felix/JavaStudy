/**
 * Ejemplo 2: Parámetros de Métodos
 * Diferentes tipos de parámetros
 */
public class Ejemplo02_Parametros {
    // Múltiples parámetros
    static void mostrarInfo(String nombre, int edad, double altura) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura + " metros");
    }
    
    // Parámetros de diferentes tipos
    static void procesarDatos(int numero, String texto, boolean activo) {
        System.out.println("Número: " + numero);
        System.out.println("Texto: " + texto);
        System.out.println("Activo: " + activo);
    }
    
    // Método sin parámetros
    static void sinParametros() {
        System.out.println("Este método no tiene parámetros");
    }
    
    public static void main(String[] args) {
        mostrarInfo("María", 28, 1.65);
        procesarDatos(100, "Ejemplo", true);
        sinParametros();
    }
}


