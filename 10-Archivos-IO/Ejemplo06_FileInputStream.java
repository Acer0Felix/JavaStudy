/**
 * Ejemplo 6: FileInputStream
 * Lectura de bytes (archivos binarios)
 */
import java.io.FileInputStream;
import java.io.IOException;

public class Ejemplo06_FileInputStream {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("archivo.bin")) {
            int byteLeido;
            int contador = 0;
            while ((byteLeido = fis.read()) != -1) {
                System.out.print((char) byteLeido);
                contador++;
            }
            System.out.println("\nTotal de bytes leídos: " + contador);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


