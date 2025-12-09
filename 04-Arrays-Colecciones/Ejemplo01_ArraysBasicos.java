/**
 * Ejemplo 1: Arrays Básicos
 * Declaración, inicialización y uso de arrays
 */
public class Ejemplo01_ArraysBasicos {
    public static void main(String[] args) {
        // Declaración e inicialización
        int[] numeros = new int[5];
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;
        
        // Inicialización directa
        int[] otrosNumeros = {1, 2, 3, 4, 5};
        
        // Acceder a elementos
        System.out.println("Primer elemento: " + numeros[0]);
        System.out.println("Último elemento: " + numeros[4]);
        
        // Longitud del array
        System.out.println("Longitud del array: " + numeros.length);
        
        // Recorrer array con for
        System.out.println("\nElementos del array:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("numeros[" + i + "] = " + numeros[i]);
        }
        
        // Recorrer con enhanced for
        System.out.println("\nOtros números:");
        for (int num : otrosNumeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}


