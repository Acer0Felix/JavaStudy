/**
 * Ejemplo 10: Métodos de Utilidad
 * Métodos comunes y reutilizables
 */
public class Ejemplo10_MetodosUtilidad {
    // Validar si un número es positivo
    static boolean esPositivo(int numero) {
        return numero > 0;
    }
    
    // Encontrar el máximo de dos números
    static int maximo(int a, int b) {
        return (a > b) ? a : b;
    }
    
    // Encontrar el mínimo de un array
    static int minimo(int[] numeros) {
        if (numeros.length == 0) return 0;
        int min = numeros[0];
        for (int num : numeros) {
            if (num < min) min = num;
        }
        return min;
    }
    
    // Verificar si un String está vacío o es null
    static boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
    
    // Formatear nombre (primera letra mayúscula)
    static String formatearNombre(String nombre) {
        if (estaVacio(nombre)) return nombre;
        return nombre.substring(0, 1).toUpperCase() + 
               nombre.substring(1).toLowerCase();
    }
    
    // Generar número aleatorio en rango
    static int numeroAleatorio(int min, int max) {
        return (int)(Math.random() * (max - min + 1)) + min;
    }
    
    public static void main(String[] args) {
        System.out.println("¿5 es positivo? " + esPositivo(5));
        System.out.println("Máximo entre 10 y 20: " + maximo(10, 20));
        
        int[] nums = {5, 2, 8, 1, 9};
        System.out.println("Mínimo del array: " + minimo(nums));
        System.out.println("¿String vacío? " + estaVacio("  "));
        System.out.println("Nombre formateado: " + formatearNombre("juan"));
        System.out.println("Número aleatorio (1-100): " + numeroAleatorio(1, 100));
    }
}


