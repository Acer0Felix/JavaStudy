/**
 * Ejemplo 10: Composición Funcional
 * Combinar funciones y operadores
 */
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Arrays;
import java.util.List;

public class Ejemplo10_ComposicionFuncional {
    public static void main(String[] args) {
        // Composición de funciones
        Function<Integer, Integer> duplicar = x -> x * 2;
        Function<Integer, Integer> sumarUno = x -> x + 1;
        
        // andThen: primero duplicar, luego sumar uno
        Function<Integer, Integer> duplicarYSumar = duplicar.andThen(sumarUno);
        System.out.println("Duplicar y sumar 5: " + duplicarYSumar.apply(5));
        
        // compose: primero sumar uno, luego duplicar
        Function<Integer, Integer> sumarYDuplicar = duplicar.compose(sumarUno);
        System.out.println("Sumar y duplicar 5: " + sumarYDuplicar.apply(5));
        
        // Composición de predicados
        Predicate<Integer> esPar = n -> n % 2 == 0;
        Predicate<Integer> esMayorQue10 = n -> n > 10;
        
        Predicate<Integer> esParYMayorQue10 = esPar.and(esMayorQue10);
        System.out.println("¿12 es par y mayor que 10? " + esParYMayorQue10.test(12));
        
        Predicate<Integer> esParOMayorQue10 = esPar.or(esMayorQue10);
        System.out.println("¿8 es par o mayor que 10? " + esParOMayorQue10.test(8));
    }
}


