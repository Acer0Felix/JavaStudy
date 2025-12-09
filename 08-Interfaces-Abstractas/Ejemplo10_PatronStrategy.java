/**
 * Ejemplo 10: Patrón Strategy con Interfaces
 * Uso práctico de interfaces para implementar patrones de diseño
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
    
    void setEstrategiaPago(EstrategiaPago estrategia) {
        this.estrategia = estrategia;
    }
    
    void realizarCompra(double cantidad) {
        if (estrategia != null) {
            estrategia.pagar(cantidad);
        }
    }
}

public class Ejemplo10_PatronStrategy {
    public static void main(String[] args) {
        Compra compra = new Compra();
        
        compra.setEstrategiaPago(new PagoTarjeta());
        compra.realizarCompra(100.0);
        
        compra.setEstrategiaPago(new PagoEfectivo());
        compra.realizarCompra(50.0);
        
        compra.setEstrategiaPago(new PagoPayPal());
        compra.realizarCompra(200.0);
    }
}


