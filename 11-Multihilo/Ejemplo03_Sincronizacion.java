/**
 * Ejemplo 3: Sincronización
 * Usar synchronized para evitar condiciones de carrera
 */
class Contador {
    private int valor = 0;
    
    // Método sincronizado
    public synchronized void incrementar() {
        valor++;
    }
    
    public synchronized int getValor() {
        return valor;
    }
}

class Incrementador extends Thread {
    private Contador contador;
    private int veces;
    
    Incrementador(Contador contador, int veces) {
        this.contador = contador;
        this.veces = veces;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < veces; i++) {
            contador.incrementar();
        }
    }
}

public class Ejemplo03_Sincronizacion {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();
        
        Incrementador t1 = new Incrementador(contador, 1000);
        Incrementador t2 = new Incrementador(contador, 1000);
        
        t1.start();
        t2.start();
        
        t1.join();
        t2.join();
        
        System.out.println("Valor final: " + contador.getValor());
    }
}


