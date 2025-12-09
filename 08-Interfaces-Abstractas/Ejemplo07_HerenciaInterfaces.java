/**
 * Ejemplo 7: Herencia de Interfaces
 * Interfaces pueden extender otras interfaces
 */
interface Animal {
    void comer();
}

interface Volador extends Animal {
    void volar();
}

interface Nadador extends Animal {
    void nadar();
}

interface Anfibio extends Volador, Nadador {
    void caminar();
}

class Pato implements Anfibio {
    @Override
    public void comer() {
        System.out.println("El pato come");
    }
    
    @Override
    public void volar() {
        System.out.println("El pato vuela");
    }
    
    @Override
    public void nadar() {
        System.out.println("El pato nada");
    }
    
    @Override
    public void caminar() {
        System.out.println("El pato camina");
    }
}

public class Ejemplo07_HerenciaInterfaces {
    public static void main(String[] args) {
        Pato pato = new Pato();
        pato.comer();
        pato.volar();
        pato.nadar();
        pato.caminar();
    }
}


