/**
 * Ejemplo 1: Herencia Básica
 * Clase padre e hija usando extends
 */
class Animal {
    String nombre;
    
    void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }
    
    void comer() {
        System.out.println("El animal está comiendo");
    }
}

class Perro extends Animal {
    void hacerSonido() {
        System.out.println("El perro ladra: ¡Guau!");
    }
    
    void correr() {
        System.out.println("El perro está corriendo");
    }
}

public class Ejemplo01_HerenciaBasica {
    public static void main(String[] args) {
        Perro perro = new Perro();
        perro.nombre = "Max";
        perro.hacerSonido(); // Método sobrescrito
        perro.comer(); // Método heredado
        perro.correr(); // Método propio
    }
}


