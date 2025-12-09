/**
 * Ejemplo 5: Operador Ternario
 * Forma abreviada de if-else
 */
public class Ejemplo05_OperadorTernario {
    public static void main(String[] args) {
        int edad = 20;
        
        // Sintaxis: condición ? valorSiVerdadero : valorSiFalso
        String mensaje = (edad >= 18) ? "Es mayor de edad" : "Es menor de edad";
        System.out.println(mensaje);
        
        // Comparar dos números
        int a = 10;
        int b = 15;
        int mayor = (a > b) ? a : b;
        System.out.println("El mayor entre " + a + " y " + b + " es: " + mayor);
        
        // Múltiples operadores ternarios anidados
        int nota = 85;
        String calificacion = (nota >= 90) ? "A" : 
                             (nota >= 80) ? "B" : 
                             (nota >= 70) ? "C" : "D";
        System.out.println("Nota: " + nota + " -> Calificación: " + calificacion);
        
        // Con expresiones
        int x = 5;
        int y = (x > 0) ? x * 2 : x + 10;
        System.out.println("x = " + x + ", y = " + y);
    }
}


