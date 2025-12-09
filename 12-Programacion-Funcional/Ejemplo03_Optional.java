/**
 * Ejemplo 3: Optional
 * Manejo de valores que pueden ser null
 */
import java.util.Optional;

public class Ejemplo03_Optional {
    public static void main(String[] args) {
        // Crear Optional
        Optional<String> opcional = Optional.of("Hola");
        Optional<String> vacio = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);
        
        // Verificar si tiene valor
        if (opcional.isPresent()) {
            System.out.println("Valor: " + opcional.get());
        }
        
        // Usar orElse
        String valor = vacio.orElse("Valor por defecto");
        System.out.println("Valor: " + valor);
        
        // Usar ifPresent
        opcional.ifPresent(v -> System.out.println("Presente: " + v));
        
        // Usar map
        Optional<Integer> longitud = opcional.map(String::length);
        longitud.ifPresent(l -> System.out.println("Longitud: " + l));
        
        // Encadenar operaciones
        Optional.of("Java")
            .map(String::toUpperCase)
            .ifPresent(System.out::println);
    }
}


