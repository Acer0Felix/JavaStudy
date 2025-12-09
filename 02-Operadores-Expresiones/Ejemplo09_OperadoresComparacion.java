/**
 * Ejemplo 9: Operadores de Comparación Avanzados
 * Comparaciones con diferentes tipos de datos
 */
public class Ejemplo09_OperadoresComparacion {
    public static void main(String[] args) {
        // Comparación de enteros
        int num1 = 10;
        int num2 = 20;
        System.out.println("num1 = " + num1 + ", num2 = " + num2);
        System.out.println("num1 < num2: " + (num1 < num2));
        System.out.println("num1 > num2: " + (num1 > num2));
        
        // Comparación de decimales
        double d1 = 3.14159;
        double d2 = 3.14;
        System.out.println("\nd1 = " + d1 + ", d2 = " + d2);
        System.out.println("d1 > d2: " + (d1 > d2));
        System.out.println("d1 == d2: " + (d1 == d2));
        
        // Comparación de caracteres (usa valores Unicode)
        char c1 = 'A';
        char c2 = 'B';
        System.out.println("\nc1 = '" + c1 + "', c2 = '" + c2 + "'");
        System.out.println("c1 < c2: " + (c1 < c2));
        System.out.println("c1 == c2: " + (c1 == c2));
        
        // Comparación de Strings (usando compareTo)
        String s1 = "apple";
        String s2 = "banana";
        System.out.println("\ns1 = \"" + s1 + "\", s2 = \"" + s2 + "\"");
        System.out.println("s1.compareTo(s2): " + s1.compareTo(s2));
        System.out.println("s1.equals(s2): " + s1.equals(s2));
        
        // Comparación de booleanos
        boolean b1 = true;
        boolean b2 = false;
        System.out.println("\nb1 = " + b1 + ", b2 = " + b2);
        System.out.println("b1 == b2: " + (b1 == b2));
    }
}


