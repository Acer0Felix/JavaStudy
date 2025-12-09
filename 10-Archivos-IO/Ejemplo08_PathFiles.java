/**
 * Ejemplo 8: Path y Files (NIO)
 * API moderna para manejo de archivos (Java 7+)
 */
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.io.IOException;
import java.util.List;

public class Ejemplo08_PathFiles {
    public static void main(String[] args) {
        Path path = Paths.get("archivo_nio.txt");
        
        try {
            // Escribir archivo
            String contenido = "Línea 1\nLínea 2\nLínea 3";
            Files.write(path, contenido.getBytes());
            System.out.println("Archivo escrito");
            
            // Leer archivo
            List<String> lineas = Files.readAllLines(path);
            System.out.println("\nContenido del archivo:");
            for (String linea : lineas) {
                System.out.println(linea);
            }
            
            // Verificar si existe
            System.out.println("\n¿Existe? " + Files.exists(path));
            System.out.println("Tamaño: " + Files.size(path) + " bytes");
            
            // Agregar al archivo
            Files.write(path, "\nLínea 4".getBytes(), StandardOpenOption.APPEND);
            System.out.println("\nLínea agregada");
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


