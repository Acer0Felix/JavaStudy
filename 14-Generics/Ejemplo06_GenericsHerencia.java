/**
 * Ejemplo 6: Generics y Herencia
 * Relaciones entre tipos genéricos
 */
class Animal {
    String nombre;
    
    Animal(String nombre) {
        this.nombre = nombre;
    }
}

class Perro extends Animal {
    Perro(String nombre) {
        super(nombre);
    }
}

class CajaAnimal<T extends Animal> {
    private T animal;
    
    void setAnimal(T animal) {
        this.animal = animal;
    }
    
    T getAnimal() {
        return animal;
    }
}

public class Ejemplo06_GenericsHerencia {
    public static void main(String[] args) {
        CajaAnimal<Perro> cajaPerro = new CajaAnimal<>();
        cajaPerro.setAnimal(new Perro("Max"));
        
        CajaAnimal<Animal> cajaAnimal = new CajaAnimal<>();
        cajaAnimal.setAnimal(new Animal("Genérico"));
        
        // No se puede asignar directamente
        // CajaAnimal<Animal> caja = cajaPerro; // Error!
    }
}


