/**
 * Ejemplo 9: Composición vs Herencia
 * "Tiene un" vs "Es un"
 */
// Composición: "Tiene un"
class Motor {
    void arrancar() {
        System.out.println("Motor arrancado");
    }
}

class Auto {
    private Motor motor; // Composición
    
    Auto() {
        motor = new Motor();
    }
    
    void conducir() {
        motor.arrancar();
        System.out.println("Auto en movimiento");
    }
}

// Herencia: "Es un"
class Vehiculo {
    void mover() {
        System.out.println("Vehículo moviéndose");
    }
}

class Moto extends Vehiculo { // Herencia
    @Override
    void mover() {
        System.out.println("Moto moviéndose");
    }
}

public class Ejemplo09_Composicion {
    public static void main(String[] args) {
        // Composición
        Auto auto = new Auto();
        auto.conducir();
        
        // Herencia
        Moto moto = new Moto();
        moto.mover();
    }
}


