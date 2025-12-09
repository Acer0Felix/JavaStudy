/**
 * Ejemplo 4: Invocar Métodos con Reflexión
 * Llamar métodos dinámicamente
 */
import java.lang.reflect.Method;

class Calculadora {
    public int sumar(int a, int b) {
        return a + b;
    }
    
    private int multiplicar(int a, int b) {
        return a * b;
    }
}

public class Ejemplo04_InvocarMetodos {
    public static void main(String[] args) {
        try {
            Calculadora calc = new Calculadora();
            Class<?> clase = calc.getClass();
            
            // Invocar método público
            Method sumar = clase.getMethod("sumar", int.class, int.class);
            int resultado = (int) sumar.invoke(calc, 5, 3);
            System.out.println("Suma: " + resultado);
            
            // Invocar método privado
            Method multiplicar = clase.getDeclaredMethod("multiplicar", int.class, int.class);
            multiplicar.setAccessible(true); // Permitir acceso a privado
            int producto = (int) multiplicar.invoke(calc, 5, 3);
            System.out.println("Multiplicación: " + producto);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


