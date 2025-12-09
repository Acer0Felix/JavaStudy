/**
 * Ejemplo 6: Jerarquía de Herencia
 * Múltiples niveles de herencia
 */
class Animal {
    void comer() {
        System.out.println("El animal come");
    }
}

class Mamifero extends Animal {
    void amamantar() {
        System.out.println("El mamífero amamanta");
    }
}

class Perro extends Mamifero {
    void ladrar() {
        System.out.println("El perro ladra");
    }
}

class Gato extends Mamifero {
    void maullar() {
        System.out.println("El gato maúlla");
    }
}

public class Ejemplo06_HerenciaMultiple {
    public static void main(String[] args) {
        Perro perro = new Perro();
        perro.comer(); // De Animal
        perro.amamantar(); // De Mamifero
        perro.ladrar(); // Propio
        
        Gato gato = new Gato();
        gato.comer(); // De Animal
        gato.amamantar(); // De Mamifero
        gato.maullar(); // Propio
    }
}


