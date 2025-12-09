/**
 * Ejemplo 7: Checked vs Unchecked Exceptions
 * Diferencias entre excepciones verificadas y no verificadas
 */
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Ejemplo07_CheckedVsUnchecked {
    // Checked Exception: debe ser declarada o manejada
    static void leerArchivo(String nombre) throws FileNotFoundException {
        FileReader file = new FileReader(nombre);
        // Código para leer archivo...
    }
    
    // Unchecked Exception: no necesita ser declarada
    static void dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("División por cero"); // RuntimeException
        }
        System.out.println("Resultado: " + (a / b));
    }
    
    public static void main(String[] args) {
        // Checked: debe manejarse con try-catch o throws
        try {
            leerArchivo("archivo.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        }
        
        // Unchecked: opcional manejarla
        try {
            dividir(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Unchecked sin try-catch (el programa puede terminar)
        dividir(10, 2); // Funciona
    }
}


