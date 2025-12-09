/**
 * Ejemplo 4: Constantes
 * Muestra cómo declarar constantes usando 'final'
 */
public class Ejemplo04_Constantes {
    // Constante a nivel de clase
    static final double PI = 3.14159;
    static final String NOMBRE_CURSO = "Java Básico";
    
    public static void main(String[] args) {
        // Constante local
        final int MAX_ESTUDIANTES = 30;
        final String ESCUELA = "Universidad Java";
        
        System.out.println("Valor de PI: " + PI);
        System.out.println("Nombre del curso: " + NOMBRE_CURSO);
        System.out.println("Máximo de estudiantes: " + MAX_ESTUDIANTES);
        System.out.println("Escuela: " + ESCUELA);
        
        // Error: no se puede modificar una constante
        // PI = 3.14; // Esto causaría un error de compilación
    }
}


