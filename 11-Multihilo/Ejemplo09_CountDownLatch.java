/**
 * Ejemplo 9: CountDownLatch
 * Sincronizar threads con contador
 */
import java.util.concurrent.CountDownLatch;

public class Ejemplo09_CountDownLatch {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(3);
        
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            new Thread(() -> {
                try {
                    Thread.sleep(1000 * id);
                    System.out.println("Thread " + id + " completado");
                    latch.countDown();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
        
        System.out.println("Esperando que todos los threads terminen...");
        latch.await();
        System.out.println("Todos los threads han terminado");
    }
}


