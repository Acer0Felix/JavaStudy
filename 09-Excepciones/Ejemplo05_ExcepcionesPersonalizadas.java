/**
 * Ejemplo 5: Excepciones Personalizadas
 * Crear tus propias excepciones
 */
class EdadInvalidaException extends Exception {
    EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}

class SaldoInsuficienteException extends RuntimeException {
    SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

class Cuenta {
    private double saldo;
    
    Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    
    void retirar(double cantidad) throws SaldoInsuficienteException {
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Disponible: $" + saldo);
        }
        saldo -= cantidad;
        System.out.println("Retiro exitoso. Saldo restante: $" + saldo);
    }
}

class Persona {
    static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad);
        }
        System.out.println("Edad válida: " + edad);
    }
}

public class Ejemplo05_ExcepcionesPersonalizadas {
    public static void main(String[] args) {
        try {
            Persona.validarEdad(25);
            Persona.validarEdad(150); // Lanza excepción
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        Cuenta cuenta = new Cuenta(100.0);
        try {
            cuenta.retirar(50.0);
            cuenta.retirar(100.0); // Lanza excepción
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


