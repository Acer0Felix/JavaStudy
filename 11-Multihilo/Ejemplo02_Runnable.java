/**
 * Ejemplo 2: Implementar Runnable
 * Otra forma de crear threads
 */
class Tarea implements Runnable {
    private String nombre;
    
    Tarea(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + ": " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Ejemplo02_Runnable {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Tarea("Tarea-1"));
        Thread t2 = new Thread(new Tarea("Tarea-2"));
        
        t1.start();
        t2.start();
        
        // Lambda expression
        Thread t3 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Lambda: " + i);
            }
        });
        t3.start();
    }
}


