/**
 * Ejemplo 3: Múltiples Interfaces
 * Una clase puede implementar varias interfaces
 */
interface Nadador {
    void nadar();
}

interface Corredor {
    void correr();
}

interface Volador {
    void volar();
}

class Pato implements Nadador, Corredor, Volador {
    @Override
    public void nadar() {
        System.out.println("El pato está nadando");
    }
    
    @Override
    public void correr() {
        System.out.println("El pato está corriendo");
    }
    
    @Override
    public void volar() {
        System.out.println("El pato está volando");
    }
}

public class Ejemplo03_MultiplesInterfaces {
    public static void main(String[] args) {
        Pato pato = new Pato();
        pato.nadar();
        pato.correr();
        pato.volar();
        
        // Puede ser tratado como cualquiera de sus interfaces
        Nadador nadador = pato;
        nadador.nadar();
    }
}


