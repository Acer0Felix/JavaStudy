/**
 * Ejemplo 6: Abstract vs Interface
 * Diferencias y cuándo usar cada uno
 */
// Clase abstracta: para clases relacionadas con estado compartido
abstract class Vehiculo {
    protected String marca;
    protected int velocidad;
    
    Vehiculo(String marca) {
        this.marca = marca;
        this.velocidad = 0;
    }
    
    abstract void acelerar();
    
    void mostrarVelocidad() {
        System.out.println(marca + " va a " + velocidad + " km/h");
    }
}

class Auto extends Vehiculo {
    Auto(String marca) {
        super(marca);
    }
    
    @Override
    void acelerar() {
        velocidad += 20;
    }
}

// Interface: para contratos que pueden ser implementados por clases no relacionadas
interface Reparable {
    void reparar();
}

interface Vendible {
    double obtenerPrecio();
}

class Bicicleta implements Reparable, Vendible {
    @Override
    public void reparar() {
        System.out.println("Reparando bicicleta");
    }
    
    @Override
    public double obtenerPrecio() {
        return 500.0;
    }
}

public class Ejemplo06_AbstractVsInterface {
    public static void main(String[] args) {
        Vehiculo auto = new Auto("Toyota");
        auto.acelerar();
        auto.mostrarVelocidad();
        
        Bicicleta bici = new Bicicleta();
        bici.reparar();
        System.out.println("Precio: $" + bici.obtenerPrecio());
    }
}


