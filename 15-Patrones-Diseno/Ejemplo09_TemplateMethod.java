/**
 * Ejemplo 9: Patrón Template Method
 * Definir estructura de algoritmo en clase base
 */
abstract class ProcesadorDatos {
    // Template method
    public final void procesar() {
        leerDatos();
        procesarDatos();
        guardarDatos();
    }
    
    protected abstract void leerDatos();
    protected abstract void procesarDatos();
    
    protected void guardarDatos() {
        System.out.println("Guardando datos...");
    }
}

class ProcesadorTexto extends ProcesadorDatos {
    @Override
    protected void leerDatos() {
        System.out.println("Leyendo texto...");
    }
    
    @Override
    protected void procesarDatos() {
        System.out.println("Procesando texto...");
    }
}

class ProcesadorImagen extends ProcesadorDatos {
    @Override
    protected void leerDatos() {
        System.out.println("Leyendo imagen...");
    }
    
    @Override
    protected void procesarDatos() {
        System.out.println("Procesando imagen...");
    }
}

public class Ejemplo09_TemplateMethod {
    public static void main(String[] args) {
        ProcesadorDatos procesadorTexto = new ProcesadorTexto();
        procesadorTexto.procesar();
        
        System.out.println();
        
        ProcesadorDatos procesadorImagen = new ProcesadorImagen();
        procesadorImagen.procesar();
    }
}


