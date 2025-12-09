/**
 * Ejemplo 2: Arrays Multidimensionales
 * Arrays de dos y más dimensiones
 */
public class Ejemplo02_ArraysMultidimensionales {
    public static void main(String[] args) {
        // Array bidimensional (matriz)
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        // Acceder a elementos
        System.out.println("Elemento [1][2]: " + matriz[1][2]);
        
        // Recorrer matriz
        System.out.println("\nMatriz completa:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        // Array tridimensional
        int[][][] cubo = new int[2][3][4];
        int valor = 1;
        for (int i = 0; i < cubo.length; i++) {
            for (int j = 0; j < cubo[i].length; j++) {
                for (int k = 0; k < cubo[i][j].length; k++) {
                    cubo[i][j][k] = valor++;
                }
            }
        }
        
        System.out.println("\nElemento [0][1][2]: " + cubo[0][1][2]);
    }
}


