/**
 * Ejemplo 10: Properties
 * Manejo de archivos de propiedades
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Ejemplo10_Properties {
    public static void main(String[] args) {
        Properties props = new Properties();
        
        // Cargar propiedades desde archivo
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
            System.out.println("Propiedades cargadas:");
            props.list(System.out);
        } catch (IOException e) {
            System.out.println("Archivo no encontrado, creando uno nuevo");
        }
        
        // Establecer propiedades
        props.setProperty("database.url", "localhost:3306");
        props.setProperty("database.user", "admin");
        props.setProperty("database.password", "secret");
        
        // Guardar propiedades
        try (FileOutputStream fos = new FileOutputStream("config.properties")) {
            props.store(fos, "Configuración de la aplicación");
            System.out.println("\nPropiedades guardadas");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
        
        // Leer propiedades
        System.out.println("\nValores:");
        System.out.println("URL: " + props.getProperty("database.url"));
        System.out.println("Usuario: " + props.getProperty("database.user"));
    }
}


