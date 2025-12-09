/**
 * Ejemplo 4: Bucle while
 * Repite código mientras una condición sea verdadera
 */
public class Ejemplo04_WhileLoop {
    public static void main(String[] args) {
        // While básico
        int contador = 1;
        System.out.println("Contador con while:");
        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++;
        }
        
        // While con condición compleja
        int numero = 1;
        int suma = 0;
        while (numero <= 10) {
            suma += numero;
            numero++;
        }
        System.out.println("\nSuma de 1 a 10: " + suma);
        
        // While con validación de entrada
        int intentos = 0;
        int valor = 0;
        while (valor != 7 && intentos < 5) {
            valor = (int)(Math.random() * 10) + 1;
            System.out.println("Intento " + (intentos + 1) + ": " + valor);
            intentos++;
        }
        
        if (valor == 7) {
            System.out.println("¡Encontraste el 7!");
        } else {
            System.out.println("No encontraste el 7 en 5 intentos");
        }
    }
}


