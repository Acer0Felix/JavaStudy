/**
 * Ejemplo 2: Clases Abstractas
 * Clases que no se pueden instanciar directamente
 */
abstract class Animal {
    String nombre;
    
    Animal(String nombre) {
        this.nombre = nombre;
    }
    
    // Método abstracto (debe ser implementado por subclases)
    abstract void hacerSonido();
    
    // Método concreto (puede ser usado o sobrescrito)
    void comer() {
        System.out.println(nombre + " está comiendo");
    }
}

class Perro extends Animal {
    Perro(String nombre) {
        super(nombre);
    }
    
    @Override
    void hacerSonido() {
        System.out.println(nombre + " ladra: ¡Guau!");
    }
}

class Gato extends Animal {
    Gato(String nombre) {
        super(nombre);
    }
    
    @Override
    void hacerSonido() {
        System.out.println(nombre + " maúlla: ¡Miau!");
    }
}

public class Ejemplo02_ClasesAbstractas {
    public static void main(String[] args) {
        // No se puede instanciar clase abstracta
        // Animal animal = new Animal("Genérico"); // Error!
        
        Animal perro = new Perro("Max");
        Animal gato = new Gato("Luna");
        
        perro.hacerSonido();
        perro.comer();
        
        gato.hacerSonido();
        gato.comer();
    }
}


