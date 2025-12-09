/**
 * Ejemplo 10: Deadlock y Cómo Evitarlo
 * Ejemplo de deadlock y solución
 */
class Recurso {
    private String nombre;
    
    Recurso(String nombre) {
        this.nombre = nombre;
    }
    
    synchronized void usar(Recurso otro) {
        System.out.println(Thread.currentThread().getName() + 
                         " tiene " + nombre + " y quiere " + otro.nombre);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        otro.usarAqui();
    }
    
    synchronized void usarAqui() {
        System.out.println(Thread.currentThread().getName() + 
                         " usando " + nombre);
    }
}

public class Ejemplo10_Deadlock {
    public static void main(String[] args) {
        Recurso recurso1 = new Recurso("Recurso 1");
        Recurso recurso2 = new Recurso("Recurso 2");
        
        // Esto puede causar deadlock
        Thread t1 = new Thread(() -> recurso1.usar(recurso2));
        Thread t2 = new Thread(() -> recurso2.usar(recurso1));
        
        t1.start();
        t2.start();
        
        // Solución: siempre adquirir recursos en el mismo orden
        // o usar timeouts en locks
    }
}


