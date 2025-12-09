/**
 * Ejemplo 7: Precedencia de Operadores
 * Muestra el orden de evaluación de operadores
 */
public class Ejemplo07_PrecedenciaOperadores {
    public static void main(String[] args) {
        // Sin paréntesis - sigue la precedencia
        int resultado1 = 2 + 3 * 4;
        System.out.println("2 + 3 * 4 = " + resultado1 + " (multiplicación primero)");
        
        // Con paréntesis - cambia el orden
        int resultado2 = (2 + 3) * 4;
        System.out.println("(2 + 3) * 4 = " + resultado2);
        
        // Expresión compleja
        int a = 5, b = 3, c = 2;
        int resultado3 = a + b * c - a / c;
        System.out.println("\na + b * c - a / c = " + resultado3);
        System.out.println("Orden: multiplicación, división, suma, resta");
        
        // Con operadores lógicos
        boolean x = true, y = false, z = true;
        boolean resultado4 = x || y && z;
        System.out.println("\nx || y && z = " + resultado4);
        System.out.println("Orden: && primero, luego ||");
        
        boolean resultado5 = (x || y) && z;
        System.out.println("(x || y) && z = " + resultado5);
        
        // Operadores de asignación
        int num = 10;
        num += 5 * 2;
        System.out.println("\nnum += 5 * 2: " + num);
        System.out.println("Se evalúa 5 * 2 primero, luego += ");
    }
}


