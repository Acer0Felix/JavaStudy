/**
 * Ejemplo 9: Serialización
 * Guardar y cargar objetos
 */
import java.io.*;

class Persona implements Serializable {
    private static final long serialVersionUID = 1L;
    String nombre;
    int edad;
    
    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + "}";
    }
}

public class Ejemplo09_Serializacion {
    public static void main(String[] args) {
        Persona persona = new Persona("Juan", 25);
        
        // Serializar (guardar)
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("persona.ser"))) {
            oos.writeObject(persona);
            System.out.println("Objeto serializado");
        } catch (IOException e) {
            System.out.println("Error al serializar: " + e.getMessage());
        }
        
        // Deserializar (cargar)
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("persona.ser"))) {
            Persona personaCargada = (Persona) ois.readObject();
            System.out.println("Objeto deserializado: " + personaCargada);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al deserializar: " + e.getMessage());
        }
    }
}


