/**
 * Ejemplo 7: Type Erasure
 * Cómo Java elimina información de tipos en tiempo de ejecución
 */
import java.util.ArrayList;
import java.util.List;

public class Ejemplo07_TypeErasure {
    public static void main(String[] args) {
        List<String> listaString = new ArrayList<>();
        List<Integer> listaInt = new ArrayList<>();
        
        // En tiempo de compilación son diferentes
        listaString.add("Hola");
        listaInt.add(42);
        
        // En tiempo de ejecución, ambos son List (type erasure)
        System.out.println("Tipo de listaString: " + listaString.getClass());
        System.out.println("Tipo de listaInt: " + listaInt.getClass());
        System.out.println("¿Mismo tipo? " + 
                         (listaString.getClass() == listaInt.getClass()));
        
        // No se puede hacer esto (type erasure)
        // if (listaString instanceof List<String>) { } // Error!
    }
}


