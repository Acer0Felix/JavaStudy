/**
 * Ejemplo 9: Validación de Entrada
 * Uso de bucles para validar entrada del usuario
 */
import java.util.Scanner;

public class Ejemplo09_ValidacionEntrada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Validar número positivo
        int numero;
        do {
            System.out.print("Ingresa un número positivo: ");
            numero = scanner.nextInt();
            if (numero <= 0) {
                System.out.println("Error: El número debe ser positivo");
            }
        } while (numero <= 0);
        System.out.println("Número válido: " + numero);
        
        // Validar rango de edad
        int edad;
        while (true) {
            System.out.print("\nIngresa tu edad (0-120): ");
            edad = scanner.nextInt();
            if (edad >= 0 && edad <= 120) {
                break;
            }
            System.out.println("Error: La edad debe estar entre 0 y 120");
        }
        System.out.println("Edad válida: " + edad);
        
        // Validar opción de menú
        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Opción 1");
            System.out.println("2. Opción 2");
            System.out.println("3. Opción 3");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción (1-4): ");
            opcion = scanner.nextInt();
            
            if (opcion < 1 || opcion > 4) {
                System.out.println("Error: Opción inválida");
            }
        } while (opcion < 1 || opcion > 4);
        
        System.out.println("Opción seleccionada: " + opcion);
        scanner.close();
    }
}


