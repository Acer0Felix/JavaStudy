/**
 * Ejemplo 4: Operadores de Asignación
 * Operadores para asignar valores
 */
public class Ejemplo04_OperadoresAsignacion {
    public static void main(String[] args) {
        int a = 10;
        System.out.println("a = " + a);
        
        // Asignación simple
        a = 5;
        System.out.println("a = 5: " + a);
        
        // Asignación con suma
        a += 3; // Equivale a: a = a + 3
        System.out.println("a += 3: " + a);
        
        // Asignación con resta
        a -= 2; // Equivale a: a = a - 2
        System.out.println("a -= 2: " + a);
        
        // Asignación con multiplicación
        a *= 2; // Equivale a: a = a * 2
        System.out.println("a *= 2: " + a);
        
        // Asignación con división
        a /= 3; // Equivale a: a = a / 3
        System.out.println("a /= 3: " + a);
        
        // Asignación con módulo
        a %= 2; // Equivale a: a = a % 2
        System.out.println("a %= 2: " + a);
        
        // Con otros tipos
        double d = 10.5;
        d += 2.5;
        System.out.println("\ndouble d += 2.5: " + d);
        
        String texto = "Hola";
        texto += " Mundo";
        System.out.println("String texto += ' Mundo': " + texto);
    }
}


