/**
 * Ejemplo 4: Encapsulamiento
 * Ocultar datos y usar getters/setters
 */
class CuentaBancaria {
    // Atributos privados
    private double saldo;
    private String numeroCuenta;
    
    // Constructor
    CuentaBancaria(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }
    
    // Getter para saldo
    public double getSaldo() {
        return saldo;
    }
    
    // Getter para número de cuenta
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    
    // Setter con validación
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito de $" + cantidad + " realizado");
        } else {
            System.out.println("Cantidad inválida");
        }
    }
    
    // Setter con validación
    public boolean retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro de $" + cantidad + " realizado");
            return true;
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida");
            return false;
        }
    }
}

public class Ejemplo04_Encapsulamiento {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("12345", 1000.0);
        System.out.println("Saldo inicial: $" + cuenta.getSaldo());
        cuenta.depositar(500.0);
        cuenta.retirar(200.0);
        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}


