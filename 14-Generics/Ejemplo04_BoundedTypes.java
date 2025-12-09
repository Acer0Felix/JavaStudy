/**
 * Ejemplo 4: Tipos Acotados (Bounded Types)
 * Limitar tipos genéricos
 */
class Numerico<T extends Number> {
    private T numero;
    
    Numerico(T numero) {
        this.numero = numero;
    }
    
    double obtenerValor() {
        return numero.doubleValue();
    }
    
    boolean esMayorQue(Numerico<?> otro) {
        return this.obtenerValor() > otro.obtenerValor();
    }
}

public class Ejemplo04_BoundedTypes {
    public static void main(String[] args) {
        Numerico<Integer> num1 = new Numerico<>(10);
        Numerico<Double> num2 = new Numerico<>(5.5);
        
        System.out.println("num1: " + num1.obtenerValor());
        System.out.println("num2: " + num2.obtenerValor());
        System.out.println("num1 > num2? " + num1.esMayorQue(num2));
        
        // Error: String no extiende Number
        // Numerico<String> num3 = new Numerico<>("test");
    }
}


