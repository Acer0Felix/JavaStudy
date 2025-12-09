/**
 * Ejemplo 4: Métodos Default en Interfaces
 * Métodos con implementación por defecto (Java 8+)
 */
interface Calculadora {
    int sumar(int a, int b);
    
    int restar(int a, int b);
    
    // Método default (tiene implementación)
    default int multiplicar(int a, int b) {
        return a * b;
    }
    
    // Método estático en interfaz
    static int dividir(int a, int b) {
        return a / b;
    }
}

class CalculadoraSimple implements Calculadora {
    @Override
    public int sumar(int a, int b) {
        return a + b;
    }
    
    @Override
    public int restar(int a, int b) {
        return a - b;
    }
    
    // multiplicar() se hereda automáticamente
}

public class Ejemplo04_InterfacesDefault {
    public static void main(String[] args) {
        Calculadora calc = new CalculadoraSimple();
        System.out.println("Suma: " + calc.sumar(10, 5));
        System.out.println("Resta: " + calc.restar(10, 5));
        System.out.println("Multiplicación: " + calc.multiplicar(10, 5));
        System.out.println("División: " + Calculadora.dividir(10, 5));
    }
}


