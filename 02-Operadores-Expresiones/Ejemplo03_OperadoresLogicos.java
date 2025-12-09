/**
 * Ejemplo 3: Operadores Lógicos
 * Operadores AND, OR, NOT
 */
public class Ejemplo03_OperadoresLogicos {
    public static void main(String[] args) {
        boolean p = true;
        boolean q = false;
        
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p && q (AND): " + (p && q));
        System.out.println("p || q (OR): " + (p || q));
        System.out.println("!p (NOT): " + (!p));
        System.out.println("!q (NOT): " + (!q));
        
        // Operadores de cortocircuito
        System.out.println("\n--- Operadores de cortocircuito ---");
        int x = 5;
        int y = 10;
        
        // && se detiene si la primera condición es falsa
        if (x > 10 && y++ > 5) {
            System.out.println("Esto no se ejecuta");
        }
        System.out.println("y después de &&: " + y); // y sigue siendo 10
        
        // || se detiene si la primera condición es verdadera
        if (x < 10 || y++ > 5) {
            System.out.println("Esto se ejecuta");
        }
        System.out.println("y después de ||: " + y); // y sigue siendo 10
    }
}


