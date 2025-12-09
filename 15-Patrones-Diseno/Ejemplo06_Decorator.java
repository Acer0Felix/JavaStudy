/**
 * Ejemplo 6: Patrón Decorator
 * Agregar funcionalidad dinámicamente
 */
interface Cafe {
    String obtenerDescripcion();
    double obtenerCosto();
}

class CafeSimple implements Cafe {
    @Override
    public String obtenerDescripcion() {
        return "Café simple";
    }
    
    @Override
    public double obtenerCosto() {
        return 2.0;
    }
}

abstract class DecoradorCafe implements Cafe {
    protected Cafe cafe;
    
    DecoradorCafe(Cafe cafe) {
        this.cafe = cafe;
    }
}

class Leche extends DecoradorCafe {
    Leche(Cafe cafe) {
        super(cafe);
    }
    
    @Override
    public String obtenerDescripcion() {
        return cafe.obtenerDescripcion() + ", Leche";
    }
    
    @Override
    public double obtenerCosto() {
        return cafe.obtenerCosto() + 0.5;
    }
}

class Azucar extends DecoradorCafe {
    Azucar(Cafe cafe) {
        super(cafe);
    }
    
    @Override
    public String obtenerDescripcion() {
        return cafe.obtenerDescripcion() + ", Azúcar";
    }
    
    @Override
    public double obtenerCosto() {
        return cafe.obtenerCosto() + 0.2;
    }
}

public class Ejemplo06_Decorator {
    public static void main(String[] args) {
        Cafe cafe = new CafeSimple();
        System.out.println(cafe.obtenerDescripcion() + " - $" + cafe.obtenerCosto());
        
        cafe = new Leche(cafe);
        System.out.println(cafe.obtenerDescripcion() + " - $" + cafe.obtenerCosto());
        
        cafe = new Azucar(cafe);
        System.out.println(cafe.obtenerDescripcion() + " - $" + cafe.obtenerCosto());
    }
}


