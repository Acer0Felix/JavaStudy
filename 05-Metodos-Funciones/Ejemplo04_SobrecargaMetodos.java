/**
 * Ejemplo 4: Sobrecarga de Métodos
 * Múltiples métodos con el mismo nombre pero diferentes parámetros
 */
public class Ejemplo04_SobrecargaMetodos {
    // Versión con dos parámetros int
    static int sumar(int a, int b) {
        return a + b;
    }
    
    // Versión con tres parámetros int
    static int sumar(int a, int b, int c) {
        return a + b + c;
    }
    
    // Versión con parámetros double
    static double sumar(double a, double b) {
        return a + b;
    }
    
    // Versión con array
    static int sumar(int[] numeros) {
        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        return suma;
    }
    
    public static void main(String[] args) {
        System.out.println("Suma de 2 enteros: " + sumar(5, 3));
        System.out.println("Suma de 3 enteros: " + sumar(5, 3, 2));
        System.out.println("Suma de 2 doubles: " + sumar(5.5, 3.2));
        
        int[] nums = {1, 2, 3, 4, 5};
        System.out.println("Suma de array: " + sumar(nums));
    }
}


