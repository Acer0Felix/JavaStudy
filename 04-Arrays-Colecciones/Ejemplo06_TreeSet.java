/**
 * Ejemplo 6: TreeSet
 * Set ordenado automáticamente
 */
import java.util.TreeSet;

public class Ejemplo06_TreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> numeros = new TreeSet<>();
        
        // Agregar elementos (se ordenan automáticamente)
        numeros.add(50);
        numeros.add(20);
        numeros.add(80);
        numeros.add(10);
        numeros.add(30);
        
        System.out.println("TreeSet ordenado: " + numeros);
        
        // Obtener primer y último elemento
        System.out.println("Primer elemento: " + numeros.first());
        System.out.println("Último elemento: " + numeros.last());
        
        // Obtener elementos menores/mayores que un valor
        System.out.println("Elementos menores que 30: " + numeros.headSet(30));
        System.out.println("Elementos mayores que 30: " + numeros.tailSet(30));
        
        // TreeSet con Strings (orden alfabético)
        TreeSet<String> palabras = new TreeSet<>();
        palabras.add("zebra");
        palabras.add("apple");
        palabras.add("banana");
        palabras.add("dog");
        
        System.out.println("\nPalabras ordenadas: " + palabras);
    }
}


