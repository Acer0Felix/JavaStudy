/**
 * Ejemplo 5: Bucle do-while
 * Ejecuta el código al menos una vez, luego verifica la condición
 */
public class Ejemplo05_DoWhileLoop {
    public static void main(String[] args) {
        // Do-while básico
        int contador = 1;
        System.out.println("Contador con do-while:");
        do {
            System.out.println("Contador: " + contador);
            contador++;
        } while (contador <= 5);
        
        // Do-while que se ejecuta al menos una vez
        int numero = 10;
        System.out.println("\nDo-while con condición falsa desde el inicio:");
        do {
            System.out.println("Este mensaje se imprime aunque la condición sea falsa");
            numero++;
        } while (numero < 10);
        
        // Menú interactivo simulado
        int opcion = 0;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Opción 1");
            System.out.println("2. Opción 2");
            System.out.println("3. Salir");
            opcion = (int)(Math.random() * 3) + 1; // Simula selección
            System.out.println("Seleccionaste: " + opcion);
        } while (opcion != 3);
        
        System.out.println("Saliendo del programa...");
    }
}


