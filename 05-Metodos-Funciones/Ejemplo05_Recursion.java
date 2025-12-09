/**
 * Ejemplo 5: Recursión
 * Métodos que se llaman a sí mismos
 */
public class Ejemplo05_Recursion {
    // Factorial recursivo
    static int factorial(int n) {
        if (n <= 1) {
            return 1; // Caso base
        }
        return n * factorial(n - 1); // Llamada recursiva
    }
    
    // Fibonacci recursivo
    static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Caso base
        }
        return fibonacci(n - 1) + fibonacci(n - 2); // Llamada recursiva
    }
    
    // Suma recursiva de array
    static int sumarRecursivo(int[] arr, int indice) {
        if (indice >= arr.length) {
            return 0; // Caso base
        }
        return arr[indice] + sumarRecursivo(arr, indice + 1);
    }
    
    // Potencia recursiva
    static int potencia(int base, int exponente) {
        if (exponente == 0) {
            return 1; // Caso base
        }
        return base * potencia(base, exponente - 1);
    }
    
    public static void main(String[] args) {
        System.out.println("Factorial de 5: " + factorial(5));
        System.out.println("Fibonacci(7): " + fibonacci(7));
        
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Suma recursiva: " + sumarRecursivo(numeros, 0));
        System.out.println("2^5 = " + potencia(2, 5));
    }
}


