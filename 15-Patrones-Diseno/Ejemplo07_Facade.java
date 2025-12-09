/**
 * Ejemplo 7: Patrón Facade
 * Interfaz simplificada para subsistemas complejos
 */
class CPU {
    public void iniciar() {
        System.out.println("CPU iniciada");
    }
}

class Memoria {
    public void cargar() {
        System.out.println("Memoria cargada");
    }
}

class Disco {
    public void leer() {
        System.out.println("Disco leyendo");
    }
}

class Computadora {
    private CPU cpu;
    private Memoria memoria;
    private Disco disco;
    
    Computadora() {
        cpu = new CPU();
        memoria = new Memoria();
        disco = new Disco();
    }
    
    public void iniciar() {
        System.out.println("Iniciando computadora...");
        cpu.iniciar();
        memoria.cargar();
        disco.leer();
        System.out.println("Computadora lista");
    }
}

public class Ejemplo07_Facade {
    public static void main(String[] args) {
        Computadora comp = new Computadora();
        comp.iniciar();
    }
}


