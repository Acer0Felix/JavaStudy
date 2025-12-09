/**
 * Ejemplo 8: Patrón Command
 * Encapsular solicitudes como objetos
 */
interface Comando {
    void ejecutar();
    void deshacer();
}

class Luz {
    private boolean encendida = false;
    
    public void encender() {
        encendida = true;
        System.out.println("Luz encendida");
    }
    
    public void apagar() {
        encendida = false;
        System.out.println("Luz apagada");
    }
    
    public boolean estaEncendida() {
        return encendida;
    }
}

class ComandoEncender implements Comando {
    private Luz luz;
    
    ComandoEncender(Luz luz) {
        this.luz = luz;
    }
    
    @Override
    public void ejecutar() {
        luz.encender();
    }
    
    @Override
    public void deshacer() {
        luz.apagar();
    }
}

class ControlRemoto {
    private Comando comando;
    
    public void setComando(Comando comando) {
        this.comando = comando;
    }
    
    public void presionarBoton() {
        comando.ejecutar();
    }
}

public class Ejemplo08_Command {
    public static void main(String[] args) {
        Luz luz = new Luz();
        Comando comando = new ComandoEncender(luz);
        
        ControlRemoto control = new ControlRemoto();
        control.setComando(comando);
        control.presionarBoton();
    }
}


