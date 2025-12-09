/**
 * Ejemplo 8: Clases y Enums en Interfaces
 * Interfaces pueden contener clases y enums
 */
interface Configuracion {
    // Constantes (implícitamente public static final)
    int MAX_USUARIOS = 100;
    String VERSION = "1.0";
    
    // Método abstracto
    void configurar();
    
    // Clase anidada
    class Utilidad {
        static void mostrarInfo() {
            System.out.println("Versión: " + VERSION);
            System.out.println("Max usuarios: " + MAX_USUARIOS);
        }
    }
    
    // Enum anidado
    enum Tipo {
        DESARROLLO, PRODUCCION, PRUEBA
    }
}

class Sistema implements Configuracion {
    @Override
    public void configurar() {
        System.out.println("Configurando sistema");
    }
}

public class Ejemplo08_ClasesAnidadasInterfaces {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        sistema.configurar();
        
        // Acceder a clase anidada
        Configuracion.Utilidad.mostrarInfo();
        
        // Acceder a enum anidado
        Configuracion.Tipo tipo = Configuracion.Tipo.PRODUCCION;
        System.out.println("Tipo: " + tipo);
    }
}


