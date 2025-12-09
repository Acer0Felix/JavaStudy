/**
 * Ejemplo 3: Clase File
 * Operaciones con archivos y directorios
 */
import java.io.File;

public class Ejemplo03_File {
    public static void main(String[] args) {
        File archivo = new File("archivo.txt");
        
        System.out.println("Nombre: " + archivo.getName());
        System.out.println("Ruta: " + archivo.getPath());
        System.out.println("Ruta absoluta: " + archivo.getAbsolutePath());
        System.out.println("¿Existe? " + archivo.exists());
        System.out.println("¿Es archivo? " + archivo.isFile());
        System.out.println("¿Es directorio? " + archivo.isDirectory());
        System.out.println("Tamaño: " + archivo.length() + " bytes");
        System.out.println("¿Se puede leer? " + archivo.canRead());
        System.out.println("¿Se puede escribir? " + archivo.canWrite());
        
        // Crear directorio
        File directorio = new File("nuevo_directorio");
        if (!directorio.exists()) {
            directorio.mkdir();
            System.out.println("\nDirectorio creado: " + directorio.getName());
        }
        
        // Listar archivos en directorio
        File dir = new File(".");
        String[] archivos = dir.list();
        if (archivos != null) {
            System.out.println("\nArchivos en directorio actual:");
            for (String nombre : archivos) {
                System.out.println("  - " + nombre);
            }
        }
    }
}


