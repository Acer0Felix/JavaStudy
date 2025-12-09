/**
 * Ejemplo 6: Alcance de Variables en Métodos
 * Variables locales, parámetros y variables de clase
 */
public class Ejemplo06_AlcanceVariables {
    // Variable de clase
    static int variableClase = 100;
    
    static void metodo1(int parametro) {
        // Variable local
        int variableLocal = 50;
        System.out.println("Parámetro: " + parametro);
        System.out.println("Variable local: " + variableLocal);
        System.out.println("Variable de clase: " + variableClase);
        
        // Modificar variable de clase
        variableClase = 200;
    }
    
    static void metodo2() {
        // No puede acceder a variableLocal de metodo1
        // System.out.println(variableLocal); // Error!
        
        // Puede acceder a variable de clase
        System.out.println("Variable de clase desde metodo2: " + variableClase);
        
        // Variable local con mismo nombre
        int variableClase = 300; // Oculta la variable de clase
        System.out.println("Variable local (oculta variable de clase): " + variableClase);
    }
    
    public static void main(String[] args) {
        metodo1(25);
        metodo2();
        System.out.println("Variable de clase en main: " + variableClase);
    }
}


