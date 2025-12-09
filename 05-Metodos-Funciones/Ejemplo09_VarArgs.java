/**
 * Ejemplo 9: Argumentos Variables (VarArgs)
 * Métodos que aceptan un número variable de argumentos
 */
public class Ejemplo09_VarArgs {
    // Método con varargs
    static int sumar(int... numeros) {
        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        return suma;
    }
    
    // Varargs con otros parámetros (varargs debe ser el último)
    static void mostrarInfo(String nombre, int... edades) {
        System.out.println("Nombre: " + nombre);
        System.out.print("Edades: ");
        for (int edad : edades) {
            System.out.print(edad + " ");
        }
        System.out.println();
    }
    
    // Múltiples tipos con varargs
    static void imprimir(String... textos) {
        for (String texto : textos) {
            System.out.print(texto + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        System.out.println("Suma de 2 números: " + sumar(5, 3));
        System.out.println("Suma de 5 números: " + sumar(1, 2, 3, 4, 5));
        System.out.println("Suma sin números: " + sumar());
        
        mostrarInfo("Juan", 25, 30, 28);
        imprimir("Hola", "Mundo", "Java");
    }
}


