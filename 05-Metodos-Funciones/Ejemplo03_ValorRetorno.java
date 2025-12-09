/**
 * Ejemplo 3: Valores de Retorno
 * Métodos que devuelven valores
 */
public class Ejemplo03_ValorRetorno {
    // Retornar int
    static int multiplicar(int a, int b) {
        return a * b;
    }
    
    // Retornar double
    static double calcularPromedio(double a, double b, double c) {
        return (a + b + c) / 3.0;
    }
    
    // Retornar String
    static String obtenerMensaje(int edad) {
        if (edad >= 18) {
            return "Es mayor de edad";
        } else {
            return "Es menor de edad";
        }
    }
    
    // Retornar boolean
    static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    // Retornar array
    static int[] crearArray(int tamaño) {
        int[] arr = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }
    
    public static void main(String[] args) {
        System.out.println("Multiplicación: " + multiplicar(5, 4));
        System.out.println("Promedio: " + calcularPromedio(85, 90, 78));
        System.out.println(obtenerMensaje(20));
        System.out.println("¿10 es par? " + esPar(10));
        
        int[] numeros = crearArray(5);
        System.out.print("Array creado: ");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}


