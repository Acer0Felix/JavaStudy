/**
 * Ejemplo 4: wait() y notify()
 * Comunicación entre threads
 */
class Buffer {
    private int valor;
    private boolean disponible = false;
    
    public synchronized void producir(int valor) throws InterruptedException {
        while (disponible) {
            wait(); // Espera hasta que se consuma
        }
        this.valor = valor;
        disponible = true;
        System.out.println("Producido: " + valor);
        notify(); // Notifica al consumidor
    }
    
    public synchronized int consumir() throws InterruptedException {
        while (!disponible) {
            wait(); // Espera hasta que se produzca
        }
        disponible = false;
        System.out.println("Consumido: " + valor);
        notify(); // Notifica al productor
        return valor;
    }
}

public class Ejemplo04_WaitNotify {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();
        
        Thread productor = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.producir(i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consumir();
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        productor.start();
        consumidor.start();
    }
}


