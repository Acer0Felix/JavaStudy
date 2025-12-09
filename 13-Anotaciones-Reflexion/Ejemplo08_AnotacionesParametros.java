/**
 * Ejemplo 8: Anotaciones en Parámetros
 * Anotar parámetros de métodos
 */
import java.lang.annotation.*;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@interface Validar {
    int min() default 0;
    int max() default 100;
}

class Validador {
    public void procesar(@Validar(min = 1, max = 10) int valor, 
                        @Validar(min = 0, max = 100) int porcentaje) {
        System.out.println("Valor: " + valor + ", Porcentaje: " + porcentaje);
    }
}

public class Ejemplo08_AnotacionesParametros {
    public static void main(String[] args) {
        try {
            Method metodo = Validador.class.getMethod("procesar", int.class, int.class);
            Parameter[] parametros = metodo.getParameters();
            
            for (Parameter param : parametros) {
                if (param.isAnnotationPresent(Validar.class)) {
                    Validar validar = param.getAnnotation(Validar.class);
                    System.out.println("Parámetro: " + param.getName());
                    System.out.println("  Min: " + validar.min());
                    System.out.println("  Max: " + validar.max());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


