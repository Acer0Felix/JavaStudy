/**
 * Ejemplo 4: throws
 * Declarar excepciones que un método puede lanzar
 */
class Calculadora {
    static int dividir(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("División por cero no permitida");
        }
        return a / b;
    }
    
    static void procesarArchivo(String nombre) throws Exception {
        if (nombre == null || nombre.isEmpty()) {
            throw new Exception("Nombre de archivo inválido");
        }
        System.out.println("Procesando archivo: " + nombre);
    }
}

public class Ejemplo04_Throws {
    public static void main(String[] args) {
        try {
            int resultado = Calculadora.dividir(10, 2);
            System.out.println("Resultado: " + resultado);
            
            Calculadora.dividir(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            Calculadora.procesarArchivo("archivo.txt");
            Calculadora.procesarArchivo(null);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


