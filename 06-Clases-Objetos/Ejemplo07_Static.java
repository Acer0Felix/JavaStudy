/**
 * Ejemplo 7: Miembros Estáticos
 * Atributos y métodos que pertenecen a la clase
 */
class Contador {
    // Variable de instancia
    private int valor;
    
    // Variable estática (compartida por todas las instancias)
    private static int totalContadores = 0;
    
    Contador() {
        valor = 0;
        totalContadores++; // Incrementa el contador estático
    }
    
    // Método de instancia
    void incrementar() {
        valor++;
    }
    
    int getValor() {
        return valor;
    }
    
    // Método estático
    static int getTotalContadores() {
        return totalContadores;
    }
    
    // Método estático de utilidad
    static int sumar(int a, int b) {
        return a + b;
    }
}

public class Ejemplo07_Static {
    public static void main(String[] args) {
        System.out.println("Total de contadores: " + Contador.getTotalContadores());
        
        Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador();
        
        System.out.println("Total de contadores: " + Contador.getTotalContadores());
        
        c1.incrementar();
        c1.incrementar();
        c2.incrementar();
        
        System.out.println("c1: " + c1.getValor());
        System.out.println("c2: " + c2.getValor());
        System.out.println("c3: " + c3.getValor());
        
        // Llamar método estático sin instancia
        System.out.println("Suma estática: " + Contador.sumar(5, 3));
    }
}


