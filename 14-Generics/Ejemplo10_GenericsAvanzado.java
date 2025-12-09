/**
 * Ejemplo 10: Generics Avanzado
 * Ejemplo completo combinando conceptos
 */
import java.util.ArrayList;
import java.util.List;

interface Procesable<T> {
    T procesar(T entrada);
}

class Procesador<T extends Number> implements Procesable<T> {
    @Override
    public T procesar(T entrada) {
        // Simulación de procesamiento
        return entrada;
    }
}

class Utilidades {
    public static <T extends Comparable<T>> List<T> ordenar(List<T> lista) {
        List<T> copia = new ArrayList<>(lista);
        copia.sort(null);
        return copia;
    }
    
    public static <T> boolean contiene(List<? extends T> lista, T elemento) {
        return lista.contains(elemento);
    }
}

public class Ejemplo10_GenericsAvanzado {
    public static void main(String[] args) {
        Procesador<Integer> procesador = new Procesador<>();
        Integer resultado = procesador.procesar(42);
        System.out.println("Resultado: " + resultado);
        
        List<Integer> numeros = new ArrayList<>();
        numeros.add(5);
        numeros.add(2);
        numeros.add(8);
        numeros.add(1);
        
        List<Integer> ordenados = Utilidades.ordenar(numeros);
        System.out.println("Ordenados: " + ordenados);
        
        System.out.println("¿Contiene 5? " + Utilidades.contiene(numeros, 5));
    }
}


