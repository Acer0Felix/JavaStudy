/**
 * Ejemplo 8: Stack Trace
 * Información sobre dónde ocurrió la excepción
 */
public class Ejemplo08_StackTrace {
    static void metodo1() {
        metodo2();
    }
    
    static void metodo2() {
        metodo3();
    }
    
    static void metodo3() {
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Excepción capturada:");
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("\nStack Trace:");
            e.printStackTrace();
            
            // Obtener stack trace como array
            StackTraceElement[] elementos = e.getStackTrace();
            System.out.println("\nPrimer elemento del stack:");
            if (elementos.length > 0) {
                System.out.println("Clase: " + elementos[0].getClassName());
                System.out.println("Método: " + elementos[0].getMethodName());
                System.out.println("Línea: " + elementos[0].getLineNumber());
            }
        }
    }
    
    public static void main(String[] args) {
        metodo1();
    }
}


