/**
 * Ejemplo 1: Interfaces Básicas
 * Definición e implementación de interfaces
 */
interface Volador {
    void volar();
    void aterrizar();
}

class Pajaro implements Volador {
    @Override
    public void volar() {
        System.out.println("El pájaro está volando");
    }
    
    @Override
    public void aterrizar() {
        System.out.println("El pájaro aterriza");
    }
}

class Avion implements Volador {
    @Override
    public void volar() {
        System.out.println("El avión está volando");
    }
    
    @Override
    public void aterrizar() {
        System.out.println("El avión aterriza");
    }
}

public class Ejemplo01_InterfacesBasicas {
    public static void main(String[] args) {
        Volador volador1 = new Pajaro();
        Volador volador2 = new Avion();
        
        volador1.volar();
        volador2.volar();
    }
}


