/**
 * Ejemplo 10: Alcance (Scope) de Variables
 * Muestra el alcance de variables locales, de instancia y de clase
 */
public class Ejemplo10_ScopeVariables {
    // Variable de clase (estática)
    static int variableClase = 100;
    
    // Variable de instancia
    int variableInstancia = 50;
    
    public static void main(String[] args) {
        // Variable local
        int variableLocal = 25;
        
        System.out.println("Variable de clase: " + variableClase);
        System.out.println("Variable local: " + variableLocal);
        
        // Bloque de código
        {
            int variableBloque = 10;
            System.out.println("Variable de bloque: " + variableBloque);
            System.out.println("Variable local (visible en bloque): " + variableLocal);
        }
        
        // variableBloque no es visible aquí
        // System.out.println(variableBloque); // Error!
        
        // Crear instancia para acceder a variable de instancia
        Ejemplo10_ScopeVariables obj = new Ejemplo10_ScopeVariables();
        System.out.println("Variable de instancia: " + obj.variableInstancia);
    }
}


