/**
 * Ejemplo 7: Bucles Anidados
 * Bucles dentro de otros bucles
 */
public class Ejemplo07_BuclesAnidados {
    public static void main(String[] args) {
        // Tabla de multiplicar completa
        System.out.println("Tabla de multiplicar:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%3d ", i * j);
            }
            System.out.println();
        }
        
        // Patrón de asteriscos
        System.out.println("\nPatrón de triángulo:");
        int filas = 5;
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // Buscar en matriz
        int[][] matriz = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int buscar = 5;
        boolean encontrado = false;
        
        buscar: for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == buscar) {
                    System.out.println("\nNúmero " + buscar + " encontrado en posición [" + i + "][" + j + "]");
                    encontrado = true;
                    break buscar;
                }
            }
        }
        
        if (!encontrado) {
            System.out.println("Número no encontrado");
        }
    }
}


