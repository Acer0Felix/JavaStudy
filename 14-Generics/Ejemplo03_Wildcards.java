/**
 * Ejemplo 3: Wildcards
 * ? extends y ? super
 */
import java.util.List;
import java.util.ArrayList;

public class Ejemplo03_Wildcards {
    // ? extends Number: acepta Number o subclases
    public static double sumar(List<? extends Number> numeros) {
        double suma = 0.0;
        for (Number num : numeros) {
            suma += num.doubleValue();
        }
        return suma;
    }
    
    // ? super Integer: acepta Integer o superclases
    public static void agregarNumeros(List<? super Integer> lista) {
        lista.add(1);
        lista.add(2);
        lista.add(3);
    }
    
    public static void main(String[] args) {
        List<Integer> enteros = new ArrayList<>();
        enteros.add(10);
        enteros.add(20);
        System.out.println("Suma de enteros: " + sumar(enteros));
        
        List<Double> decimales = new ArrayList<>();
        decimales.add(1.5);
        decimales.add(2.5);
        System.out.println("Suma de decimales: " + sumar(decimales));
        
        List<Number> numeros = new ArrayList<>();
        agregarNumeros(numeros);
        System.out.println("Números agregados: " + numeros);
    }
}


