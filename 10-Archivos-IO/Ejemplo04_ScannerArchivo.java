/**
 * Ejemplo 4: Scanner con Archivos
 * Leer archivos usando Scanner
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejemplo04_ScannerArchivo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(new File("datos.txt"))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                System.out.println("Línea: " + linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        }
        
        // Leer números del archivo
        try (Scanner scanner = new Scanner(new File("numeros.txt"))) {
            while (scanner.hasNextInt()) {
                int numero = scanner.nextInt();
                System.out.println("Número: " + numero);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado");
        }
    }
}


