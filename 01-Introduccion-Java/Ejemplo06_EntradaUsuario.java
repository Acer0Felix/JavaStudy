/**
 * Ejemplo 6: Entrada del Usuario
 * Muestra cómo leer datos del usuario usando Scanner
 */
import java.util.Scanner;

public class Ejemplo06_EntradaUsuario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();
        
        System.out.print("Ingresa tu altura (metros): ");
        double altura = scanner.nextDouble();
        
        System.out.println("\n--- Información ingresada ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura + " metros");
        
        scanner.close();
    }
}


