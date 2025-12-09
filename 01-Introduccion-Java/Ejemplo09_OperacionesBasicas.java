/**
 * Ejemplo 9: Operaciones Básicas
 * Muestra operaciones aritméticas básicas
 */
public class Ejemplo09_OperacionesBasicas {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        
        // Suma
        int suma = a + b;
        System.out.println(a + " + " + b + " = " + suma);
        
        // Resta
        int resta = a - b;
        System.out.println(a + " - " + b + " = " + resta);
        
        // Multiplicación
        int multiplicacion = a * b;
        System.out.println(a + " * " + b + " = " + multiplicacion);
        
        // División
        int division = a / b;
        System.out.println(a + " / " + b + " = " + division);
        
        // Módulo (resto de la división)
        int modulo = a % b;
        System.out.println(a + " % " + b + " = " + modulo);
        
        // División con decimales
        double divisionDecimal = (double) a / b;
        System.out.println(a + " / " + b + " = " + divisionDecimal + " (decimal)");
    }
}


