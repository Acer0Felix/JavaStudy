/**
 * Ejemplo 6: Colecciones Concurrentes
 * Colecciones thread-safe
 */
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Ejemplo06_ConcurrentCollections {
    public static void main(String[] args) {
        // ConcurrentHashMap - thread-safe
        ConcurrentHashMap<String, Integer> mapa = new ConcurrentHashMap<>();
        mapa.put("Uno", 1);
        mapa.put("Dos", 2);
        System.out.println("Mapa: " + mapa);
        
        // CopyOnWriteArrayList - thread-safe
        CopyOnWriteArrayList<String> lista = new CopyOnWriteArrayList<>();
        lista.add("A");
        lista.add("B");
        System.out.println("Lista: " + lista);
        
        // BlockingQueue - thread-safe
        BlockingQueue<String> cola = new LinkedBlockingQueue<>();
        cola.offer("Mensaje 1");
        cola.offer("Mensaje 2");
        System.out.println("Cola: " + cola);
        
        try {
            String mensaje = cola.take();
            System.out.println("Mensaje tomado: " + mensaje);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


