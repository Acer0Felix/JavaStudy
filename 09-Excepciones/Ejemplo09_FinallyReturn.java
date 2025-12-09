/**
 * Ejemplo 9: return en finally
 * Comportamiento de return en bloques finally
 */
public class Ejemplo09_FinallyReturn {
    static int metodo1() {
        try {
            return 1;
        } finally {
            System.out.println("Finally en metodo1");
            // return en finally sobrescribe el return del try
            return 2;
        }
    }
    
    static int metodo2() {
        try {
            throw new RuntimeException("Error");
        } catch (RuntimeException e) {
            return 3;
        } finally {
            System.out.println("Finally en metodo2");
            return 4; // Sobrescribe el return del catch
        }
    }
    
    static void metodo3() {
        try {
            System.out.println("En try");
            return;
        } finally {
            System.out.println("Finally siempre se ejecuta antes del return");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("metodo1 retorna: " + metodo1());
        System.out.println("metodo2 retorna: " + metodo2());
        metodo3();
    }
}


