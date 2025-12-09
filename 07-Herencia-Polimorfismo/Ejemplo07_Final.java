/**
 * Ejemplo 7: Palabra clave 'final'
 * Prevenir herencia o sobrescritura
 */
class ClaseFinal {
    final int VALOR = 100; // Constante
    
    final void metodoFinal() {
        System.out.println("Este método no puede ser sobrescrito");
    }
}

// No se puede heredar de una clase final
// class Hijo extends ClaseFinal { } // Error si ClaseFinal fuera final

class ClaseNormal {
    final void metodoFinal() {
        System.out.println("Método final en clase normal");
    }
    
    void metodoNormal() {
        System.out.println("Método normal");
    }
}

class Hijo extends ClaseNormal {
    // No se puede sobrescribir método final
    // void metodoFinal() { } // Error!
    
    @Override
    void metodoNormal() {
        System.out.println("Método normal sobrescrito");
    }
}

public class Ejemplo07_Final {
    public static void main(String[] args) {
        ClaseFinal obj = new ClaseFinal();
        System.out.println("Valor constante: " + obj.VALOR);
        obj.metodoFinal();
        
        Hijo hijo = new Hijo();
        hijo.metodoFinal(); // Heredado, no sobrescrito
        hijo.metodoNormal(); // Sobrescrito
    }
}


