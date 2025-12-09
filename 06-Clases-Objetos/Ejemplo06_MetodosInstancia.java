/**
 * Ejemplo 6: Métodos de Instancia
 * Métodos que operan sobre objetos específicos
 */
class Calculadora {
    private double resultado;
    
    Calculadora() {
        resultado = 0;
    }
    
    // Métodos de instancia
    void sumar(double valor) {
        resultado += valor;
    }
    
    void restar(double valor) {
        resultado -= valor;
    }
    
    void multiplicar(double valor) {
        resultado *= valor;
    }
    
    void dividir(double valor) {
        if (valor != 0) {
            resultado /= valor;
        } else {
            System.out.println("Error: División por cero");
        }
    }
    
    double getResultado() {
        return resultado;
    }
    
    void reset() {
        resultado = 0;
    }
}

public class Ejemplo06_MetodosInstancia {
    public static void main(String[] args) {
        Calculadora calc1 = new Calculadora();
        calc1.sumar(10);
        calc1.multiplicar(3);
        System.out.println("Calculadora 1: " + calc1.getResultado());
        
        Calculadora calc2 = new Calculadora();
        calc2.sumar(20);
        calc2.restar(5);
        System.out.println("Calculadora 2: " + calc2.getResultado());
        
        // Cada objeto mantiene su propio estado
        System.out.println("Calculadora 1 sigue siendo: " + calc1.getResultado());
    }
}


