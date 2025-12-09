/**
 * Ejemplo 2: Patrón Factory
 * Crear objetos sin especificar la clase exacta
 */
interface Animal {
    void hacerSonido();
}

class Perro implements Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau!");
    }
}

class Gato implements Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau!");
    }
}

class AnimalFactory {
    public static Animal crearAnimal(String tipo) {
        if (tipo.equalsIgnoreCase("perro")) {
            return new Perro();
        } else if (tipo.equalsIgnoreCase("gato")) {
            return new Gato();
        }
        throw new IllegalArgumentException("Tipo de animal desconocido: " + tipo);
    }
}

public class Ejemplo02_Factory {
    public static void main(String[] args) {
        Animal perro = AnimalFactory.crearAnimal("perro");
        Animal gato = AnimalFactory.crearAnimal("gato");
        
        perro.hacerSonido();
        gato.hacerSonido();
    }
}


