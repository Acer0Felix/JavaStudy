/**
 * Ejemplo 1: Thread Básico
 * Crear y ejecutar threads
 */
class MiThread extends Thread {
    private String nombre;
    
    MiThread(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + ": " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(nombre + " interrumpido");
            }
        }
    }
}

public class Ejemplo01_ThreadBasico {
    public static void main(String[] args) {
        MiThread thread1 = new MiThread("Thread-1");
        MiThread thread2 = new MiThread("Thread-2");
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Todos los threads terminaron");
    }
}


