/**
 * Ejemplo 3: Patrón Observer
 * Notificar cambios a múltiples observadores
 */
import java.util.ArrayList;
import java.util.List;

interface Observador {
    void actualizar(String mensaje);
}

class Sujeto {
    private List<Observador> observadores = new ArrayList<>();
    private String estado;
    
    public void agregarObservador(Observador observador) {
        observadores.add(observador);
    }
    
    public void notificarObservadores(String mensaje) {
        for (Observador obs : observadores) {
            obs.actualizar(mensaje);
        }
    }
    
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificarObservadores("Estado cambiado a: " + nuevoEstado);
    }
}

class ObservadorConcreto implements Observador {
    private String nombre;
    
    ObservadorConcreto(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void actualizar(String mensaje) {
        System.out.println(nombre + " recibió: " + mensaje);
    }
}

public class Ejemplo03_Observer {
    public static void main(String[] args) {
        Sujeto sujeto = new Sujeto();
        sujeto.agregarObservador(new ObservadorConcreto("Observador 1"));
        sujeto.agregarObservador(new ObservadorConcreto("Observador 2"));
        
        sujeto.cambiarEstado("Nuevo Estado");
    }
}


