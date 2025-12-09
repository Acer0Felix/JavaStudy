/**
 * Ejemplo 1: Excepciones Básicas
 * try-catch para manejar excepciones
 */
public class Ejemplo01_ExcepcionesBasicas {
    public static void main(String[] args) {
        // División por cero
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Acceso a índice inválido
        try {
            int[] numeros = {1, 2, 3};
            System.out.println(numeros[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Null pointer
        try {
            String texto = null;
            System.out.println(texto.length());
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("Programa continúa después de las excepciones");
    }
}


