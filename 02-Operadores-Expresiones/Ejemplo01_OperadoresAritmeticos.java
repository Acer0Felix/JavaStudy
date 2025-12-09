/**
 * Ejemplo 1: Operadores Aritméticos
 * Muestra los operadores aritméticos básicos
 */
public class Ejemplo01_OperadoresAritmeticos {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Suma (a + b): " + (a + b));
        System.out.println("Resta (a - b): " + (a - b));
        System.out.println("Multiplicación (a * b): " + (a * b));
        System.out.println("División (a / b): " + (a / b));
        System.out.println("Módulo (a % b): " + (a % b));
        
        // Operadores de incremento y decremento
        int x = 5;
        System.out.println("\nx = " + x);
        System.out.println("x++ (post-incremento): " + (x++));
        System.out.println("x ahora es: " + x);
        System.out.println("++x (pre-incremento): " + (++x));
        System.out.println("x-- (post-decremento): " + (x--));
        System.out.println("--x (pre-decremento): " + (--x));
    }
}


