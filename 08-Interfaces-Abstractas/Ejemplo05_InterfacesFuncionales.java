/**
 * Ejemplo 5: Interfaces Funcionales
 * Interfaces con un solo método abstracto (Java 8+)
 */
@FunctionalInterface
interface Operacion {
    int ejecutar(int a, int b);
}

public class Ejemplo05_InterfacesFuncionales {
    public static void main(String[] args) {
        // Implementación con clase anónima
        Operacion suma = new Operacion() {
            @Override
            public int ejecutar(int a, int b) {
                return a + b;
            }
        };
        
        // Implementación con lambda (más conciso)
        Operacion resta = (a, b) -> a - b;
        Operacion multiplicacion = (a, b) -> a * b;
        
        System.out.println("Suma: " + suma.ejecutar(10, 5));
        System.out.println("Resta: " + resta.ejecutar(10, 5));
        System.out.println("Multiplicación: " + multiplicacion.ejecutar(10, 5));
    }
}


