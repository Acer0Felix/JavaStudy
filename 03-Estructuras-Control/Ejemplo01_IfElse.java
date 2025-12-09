/**
 * Ejemplo 1: Estructura if-else
 * Toma decisiones basadas en condiciones
 */
public class Ejemplo01_IfElse {
    public static void main(String[] args) {
        int edad = 20;
        
        // if simple
        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }
        
        // if-else
        if (edad >= 18) {
            System.out.println("Puede votar");
        } else {
            System.out.println("No puede votar");
        }
        
        // if-else if-else
        int nota = 85;
        if (nota >= 90) {
            System.out.println("Calificación: A");
        } else if (nota >= 80) {
            System.out.println("Calificación: B");
        } else if (nota >= 70) {
            System.out.println("Calificación: C");
        } else {
            System.out.println("Calificación: D");
        }
    }
}


