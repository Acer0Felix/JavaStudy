/**
 * Ejemplo 3: Bucle for
 * Repite código un número determinado de veces
 */
public class Ejemplo03_ForLoop {
    public static void main(String[] args) {
        // For básico
        System.out.println("Contador del 1 al 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
        
        // For con decremento
        System.out.println("\nContador regresivo:");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // For con incremento de 2
        System.out.println("\nNúmeros pares del 0 al 10:");
        for (int i = 0; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // For anidado
        System.out.println("\nTabla de multiplicar del 5:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
        
        // For mejorado (enhanced for)
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("\nElementos del array:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}


