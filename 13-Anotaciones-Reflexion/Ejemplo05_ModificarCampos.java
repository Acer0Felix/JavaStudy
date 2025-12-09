/**
 * Ejemplo 5: Modificar Campos con Reflexión
 * Acceder y modificar campos privados
 */
import java.lang.reflect.Field;

class Configuracion {
    private String servidor = "localhost";
    private int puerto = 8080;
    
    public void mostrar() {
        System.out.println("Servidor: " + servidor + ", Puerto: " + puerto);
    }
}

public class Ejemplo05_ModificarCampos {
    public static void main(String[] args) {
        try {
            Configuracion config = new Configuracion();
            config.mostrar();
            
            Class<?> clase = config.getClass();
            
            // Modificar campo privado
            Field servidor = clase.getDeclaredField("servidor");
            servidor.setAccessible(true);
            servidor.set(config, "nuevo-servidor.com");
            
            Field puerto = clase.getDeclaredField("puerto");
            puerto.setAccessible(true);
            puerto.setInt(config, 9090);
            
            System.out.println("\nDespués de modificar:");
            config.mostrar();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


