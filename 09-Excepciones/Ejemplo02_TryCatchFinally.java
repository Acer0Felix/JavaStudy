/**
 * Ejemplo 2: try-catch-finally
 * Bloque finally siempre se ejecuta
 */
public class Ejemplo02_TryCatchFinally {
    public static void main(String[] args) {
        try {
            int resultado = 10 / 2;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Bloque finally siempre se ejecuta");
        }
        
        System.out.println();
        
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error capturado: " + e.getMessage());
        } finally {
            System.out.println("Finally se ejecuta incluso con excepción");
        }
    }
}


