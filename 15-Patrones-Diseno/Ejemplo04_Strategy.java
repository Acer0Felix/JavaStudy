/**
 * Ejemplo 4: Patrón Strategy
 * Intercambiar algoritmos en tiempo de ejecución
 */
interface EstrategiaPago {
    void pagar(double cantidad);
}

class PagoTarjeta implements EstrategiaPago {
    @Override
    public void pagar(double cantidad) {
        System.out.println("Pagando $" + cantidad + " con tarjeta");
    }
}

class PagoEfectivo implements EstrategiaPago {
    @Override
    public void pagar(double cantidad) {
        System.out.println("Pagando $" + cantidad + " en efectivo");
    }
}

class PagoPayPal implements EstrategiaPago {
    @Override
    public void pagar(double cantidad) {
        System.out.println("Pagando $" + cantidad + " con PayPal");
    }
}

class Compra {
    private EstrategiaPago estrategia;
    
    public void setEstrategiaPago(EstrategiaPago estrategia) {
        this.estrategia = estrategia;
    }
    
    public void realizarCompra(double cantidad) {
        if (estrategia != null) {
            estrategia.pagar(cantidad);
        }
    }
}

public class Ejemplo04_Strategy {
    public static void main(String[] args) {
        Compra compra = new Compra();
        
        compra.setEstrategiaPago(new PagoTarjeta());
        compra.realizarCompra(100.0);
        
        compra.setEstrategiaPago(new PagoEfectivo());
        compra.realizarCompra(50.0);
    }
}


