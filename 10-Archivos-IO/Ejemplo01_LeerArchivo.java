/**
 * Ejemplo 1: Leer Archivo
 * Lectura básica de archivos de texto
 */
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Ejemplo01_LeerArchivo {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader("archivo.txt"))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }
}


