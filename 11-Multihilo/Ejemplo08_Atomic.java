/**
 * Ejemplo 8: Clases Atómicas
 * Operaciones atómicas thread-safe
 */
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Ejemplo08_Atomic {
    private static AtomicInteger contador = new AtomicInteger(0);
    private static AtomicLong suma = new AtomicLong(0);
    
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                contador.incrementAndGet();
                suma.addAndGet(i);
            }
        });
        
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                contador.incrementAndGet();
                suma.addAndGet(i);
            }
        });
        
        t1.start();
        t2.start();
        
        t1.join();
        t2.join();
        
        System.out.println("Contador final: " + contador.get());
        System.out.println("Suma final: " + suma.get());
    }
}


