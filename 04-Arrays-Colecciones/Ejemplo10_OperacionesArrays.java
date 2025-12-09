/**
 * Ejemplo 10: Operaciones con Arrays
 * Búsqueda, ordenamiento y otras operaciones comunes
 */
import java.util.Arrays;

public class Ejemplo10_OperacionesArrays {
    public static void main(String[] args) {
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Array original: " + Arrays.toString(numeros));
        
        // Ordenar array
        Arrays.sort(numeros);
        System.out.println("Array ordenado: " + Arrays.toString(numeros));
        
        // Búsqueda binaria (requiere array ordenado)
        int indice = Arrays.binarySearch(numeros, 25);
        System.out.println("Índice de 25: " + indice);
        
        // Rellenar array con valor
        int[] nuevoArray = new int[5];
        Arrays.fill(nuevoArray, 10);
        System.out.println("Array rellenado: " + Arrays.toString(nuevoArray));
        
        // Copiar array
        int[] copia = Arrays.copyOf(numeros, numeros.length);
        System.out.println("Copia del array: " + Arrays.toString(copia));
        
        // Comparar arrays
        System.out.println("¿Arrays iguales? " + Arrays.equals(numeros, copia));
        
        // Convertir a String
        String arrayString = Arrays.toString(numeros);
        System.out.println("Array como String: " + arrayString);
        
        // Búsqueda manual
        int buscar = 22;
        boolean encontrado = false;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                System.out.println("Encontrado en posición: " + i);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No encontrado");
        }
    }
}


