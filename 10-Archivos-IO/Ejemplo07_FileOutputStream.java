/**
 * Ejemplo 7: FileOutputStream
 * Escritura de bytes (archivos binarios)
 */
import java.io.FileOutputStream;
import java.io.IOException;

public class Ejemplo07_FileOutputStream {
    public static void main(String[] args) {
        try (FileOutputStream fos = new FileOutputStream("salida.bin")) {
            String texto = "Hola Mundo";
            byte[] bytes = texto.getBytes();
            fos.write(bytes);
            System.out.println("Archivo binario escrito");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


