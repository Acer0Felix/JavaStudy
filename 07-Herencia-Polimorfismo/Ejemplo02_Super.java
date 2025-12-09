/**
 * Ejemplo 2: Palabra clave 'super'
 * Acceder a miembros de la clase padre
 */
class Vehiculo {
    String marca;
    
    Vehiculo(String marca) {
        this.marca = marca;
        System.out.println("Constructor de Vehículo");
    }
    
    void mostrarInfo() {
        System.out.println("Marca: " + marca);
    }
}

class Auto extends Vehiculo {
    int puertas;
    
    Auto(String marca, int puertas) {
        super(marca); // Llamar constructor del padre
        this.puertas = puertas;
        System.out.println("Constructor de Auto");
    }
    
    @Override
    void mostrarInfo() {
        super.mostrarInfo(); // Llamar método del padre
        System.out.println("Puertas: " + puertas);
    }
}

public class Ejemplo02_Super {
    public static void main(String[] args) {
        Auto auto = new Auto("Toyota", 4);
        auto.mostrarInfo();
    }
}


