/**
 * Ejemplo 2: Operadores Relacionales
 * Comparan valores y devuelven boolean
 */
public class Ejemplo02_OperadoresRelacionales {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        int c = 10;
        
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);
        System.out.println("a == b (igual a): " + (a == b));
        System.out.println("a == c (igual a): " + (a == c));
        System.out.println("a != b (diferente de): " + (a != b));
        System.out.println("a > b (mayor que): " + (a > b));
        System.out.println("a < b (menor que): " + (a < b));
        System.out.println("a >= c (mayor o igual): " + (a >= c));
        System.out.println("b <= a (menor o igual): " + (b <= a));
        
        // Comparación de Strings
        String str1 = "Hola";
        String str2 = "Hola";
        String str3 = new String("Hola");
        
        System.out.println("\nstr1 == str2: " + (str1 == str2));
        System.out.println("str1.equals(str2): " + str1.equals(str2));
        System.out.println("str1 == str3: " + (str1 == str3));
        System.out.println("str1.equals(str3): " + str1.equals(str3));
    }
}


