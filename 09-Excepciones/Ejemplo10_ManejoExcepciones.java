/**
 * Ejemplo 10: Buenas Prácticas de Manejo de Excepciones
 * Ejemplos de cómo manejar excepciones correctamente
 */
import java.util.Scanner;

class Validador {
    static int leerEntero(String mensaje) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número válido");
            }
        }
    }
    
    static double leerDouble(String mensaje) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número válido");
            }
        }
    }
}

class CalculadoraSegura {
    static double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        return a / b;
    }
}

public class Ejemplo10_ManejoExcepciones {
    public static void main(String[] args) {
        // Validación de entrada
        int numero = Validador.leerEntero("Ingresa un número: ");
        System.out.println("Número ingresado: " + numero);
        
        // Operación segura
        try {
            double resultado = CalculadoraSegura.dividir(10, 2);
            System.out.println("Resultado: " + resultado);
            
            CalculadoraSegura.dividir(10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


