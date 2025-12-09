/**
 * Ejemplo 4: Polimorfismo
 * Tratar objetos de subclases como objetos de la superclase
 */
class Instrumento {
    void tocar() {
        System.out.println("Tocando instrumento");
    }
}

class Piano extends Instrumento {
    @Override
    void tocar() {
        System.out.println("Tocando piano");
    }
}

class Guitarra extends Instrumento {
    @Override
    void tocar() {
        System.out.println("Tocando guitarra");
    }
}

public class Ejemplo04_Polimorfismo {
    public static void main(String[] args) {
        // Polimorfismo: referencia de tipo padre apunta a objeto hijo
        Instrumento instrumento1 = new Piano();
        Instrumento instrumento2 = new Guitarra();
        
        instrumento1.tocar(); // Llama al método de Piano
        instrumento2.tocar(); // Llama al método de Guitarra
        
        // Array polimórfico
        Instrumento[] orquesta = {
            new Piano(),
            new Guitarra(),
            new Piano()
        };
        
        System.out.println("\nOrquesta:");
        for (Instrumento inst : orquesta) {
            inst.tocar(); // Polimorfismo en acción
        }
    }
}


