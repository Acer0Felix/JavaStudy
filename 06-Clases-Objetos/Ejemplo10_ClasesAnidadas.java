/**
 * Ejemplo 10: Clases Anidadas
 * Clases dentro de otras clases
 */
class Externa {
    private int valorExterno = 10;
    
    // Clase interna (inner class)
    class Interna {
        void mostrar() {
            System.out.println("Valor externo: " + valorExterno);
        }
    }
    
    // Clase estática anidada
    static class EstaticaAnidada {
        static void mostrar() {
            System.out.println("Clase estática anidada");
        }
    }
    
    // Método que crea y usa clase interna
    void usarClaseInterna() {
        Interna interna = new Interna();
        interna.mostrar();
    }
}

public class Ejemplo10_ClasesAnidadas {
    public static void main(String[] args) {
        Externa externa = new Externa();
        externa.usarClaseInterna();
        
        // Crear clase interna desde fuera
        Externa.Interna interna = externa.new Interna();
        interna.mostrar();
        
        // Usar clase estática anidada
        Externa.EstaticaAnidada.mostrar();
    }
}


