/**
 * Ejemplo 9: Métodos Estáticos Genéricos
 * Métodos estáticos con tipos genéricos
 */
import java.util.Arrays;
import java.util.List;

public class Ejemplo09_GenericsMetodosEstaticos {
    // Método estático genérico
    public static <T> void intercambiar(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // Método estático genérico con tipo acotado
    public static <T extends Comparable<T>> T maximo(T[] array) {
        if (array.length == 0) return null;
        T max = array[0];
        for (T elemento : array) {
            if (elemento.compareTo(max) > 0) {
                max = elemento;
            }
        }
        return max;
    }
    
    // Método estático genérico con wildcard
    public static void imprimirLista(List<?> lista) {
        for (Object elemento : lista) {
            System.out.print(elemento + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        String[] palabras = {"Uno", "Dos", "Tres"};
        intercambiar(palabras, 0, 2);
        System.out.println(Arrays.toString(palabras));
        
        Integer[] numeros = {5, 2, 8, 1, 9};
        System.out.println("Máximo: " + maximo(numeros));
        
        List<String> lista = Arrays.asList("A", "B", "C");
        imprimirLista(lista);
    }
}


