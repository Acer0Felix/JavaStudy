/**
 * Ejemplo 2: Escribir Archivo
 * Escritura básica en archivos de texto
 */
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class Ejemplo02_EscribirArchivo {
    public static void main(String[] args) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("salida.txt"))) {
            writer.write("Línea 1");
            writer.newLine();
            writer.write("Línea 2");
            writer.newLine();
            writer.write("Línea 3");
            System.out.println("Archivo escrito exitosamente");
        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }
}


