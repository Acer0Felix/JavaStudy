/**
 * Ejemplo 7: Parámetros por Referencia
 * Cómo los objetos se pasan por referencia
 */
public class Ejemplo07_ParametrosReferencia {
    // Modificar array (se pasa por referencia)
    static void modificarArray(int[] arr) {
        arr[0] = 999;
        System.out.println("Dentro del método, arr[0] = " + arr[0]);
    }
    
    // Crear nuevo array (no modifica el original)
    static void crearNuevoArray(int[] arr) {
        arr = new int[]{100, 200, 300};
        System.out.println("Dentro del método, nuevo array creado");
    }
    
    // Modificar valor primitivo (se pasa por valor)
    static void modificarPrimitivo(int valor) {
        valor = 999;
        System.out.println("Dentro del método, valor = " + valor);
    }
    
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Antes: numeros[0] = " + numeros[0]);
        modificarArray(numeros);
        System.out.println("Después: numeros[0] = " + numeros[0]);
        
        System.out.println("\n--- Primitivo ---");
        int x = 10;
        System.out.println("Antes: x = " + x);
        modificarPrimitivo(x);
        System.out.println("Después: x = " + x);
    }
}


