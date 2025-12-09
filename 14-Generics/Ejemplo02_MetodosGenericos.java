/**
 * Ejemplo 2: Métodos Genéricos
 * Métodos que aceptan tipos genéricos
 */
public class Ejemplo02_MetodosGenericos {
    // Método genérico
    public static <T> void imprimir(T elemento) {
        System.out.println(elemento);
    }
    
    // Método genérico con múltiples tipos
    public static <T, U> void imprimirDos(T primero, U segundo) {
        System.out.println(primero + " - " + segundo);
    }
    
    // Método genérico que retorna tipo genérico
    public static <T> T obtenerPrimero(T[] array) {
        return array.length > 0 ? array[0] : null;
    }
    
    public static void main(String[] args) {
        imprimir("Hola");
        imprimir(42);
        imprimir(3.14);
        
        imprimirDos("Nombre", 25);
        
        String[] palabras = {"Uno", "Dos", "Tres"};
        System.out.println("Primero: " + obtenerPrimero(palabras));
    }
}


