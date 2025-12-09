/**
 * Ejemplo 5: PrintWriter
 * Escritura formateada en archivos
 */
import java.io.PrintWriter;
import java.io.IOException;

public class Ejemplo05_PrintWriter {
    public static void main(String[] args) {
        try (PrintWriter writer = new PrintWriter("formateado.txt")) {
            writer.println("Línea 1");
            writer.printf("Número: %d%n", 42);
            writer.printf("Decimal: %.2f%n", 3.14159);
            writer.printf("Texto: %s%n", "Hola");
            writer.println("Línea final");
            System.out.println("Archivo escrito con PrintWriter");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


