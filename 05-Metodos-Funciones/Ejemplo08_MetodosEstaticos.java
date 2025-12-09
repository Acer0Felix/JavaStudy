/**
 * Ejemplo 8: Métodos Estáticos
 * Métodos que pertenecen a la clase, no a la instancia
 */
public class Ejemplo08_MetodosEstaticos {
    // Variable estática
    static int contador = 0;
    
    // Método estático
    static void incrementarContador() {
        contador++;
    }
    
    static int obtenerContador() {
        return contador;
    }
    
    // Método estático de utilidad
    static double calcularAreaCirculo(double radio) {
        return Math.PI * radio * radio;
    }
    
    // Método estático que llama a otro método estático
    static void mostrarArea(double radio) {
        double area = calcularAreaCirculo(radio);
        System.out.println("Área del círculo (radio=" + radio + "): " + area);
    }
    
    public static void main(String[] args) {
        // Llamar métodos estáticos sin crear instancia
        incrementarContador();
        incrementarContador();
        System.out.println("Contador: " + obtenerContador());
        
        mostrarArea(5.0);
        mostrarArea(10.0);
    }
}


