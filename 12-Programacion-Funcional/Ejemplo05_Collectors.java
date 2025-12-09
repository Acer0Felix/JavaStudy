/**
 * Ejemplo 5: Collectors
 * Agrupar y recolectar datos de Streams
 */
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Persona {
    String nombre;
    int edad;
    
    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    int getEdad() { return edad; }
    String getNombre() { return nombre; }
}

public class Ejemplo05_Collectors {
    public static void main(String[] args) {
        List<Persona> personas = Arrays.asList(
            new Persona("Ana", 25),
            new Persona("Luis", 30),
            new Persona("María", 25),
            new Persona("Pedro", 30)
        );
        
        // Agrupar por edad
        Map<Integer, List<Persona>> porEdad = personas.stream()
            .collect(Collectors.groupingBy(Persona::getEdad));
        System.out.println("Por edad: " + porEdad);
        
        // Contar
        long cantidad = personas.stream()
            .collect(Collectors.counting());
        System.out.println("Cantidad: " + cantidad);
        
        // Joining
        String nombres = personas.stream()
            .map(Persona::getNombre)
            .collect(Collectors.joining(", "));
        System.out.println("Nombres: " + nombres);
        
        // Promedio
        double promedioEdad = personas.stream()
            .collect(Collectors.averagingInt(Persona::getEdad));
        System.out.println("Promedio de edad: " + promedioEdad);
    }
}


