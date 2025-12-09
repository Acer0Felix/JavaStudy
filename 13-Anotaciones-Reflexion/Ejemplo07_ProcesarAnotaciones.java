/**
 * Ejemplo 7: Procesar Anotaciones
 * Leer anotaciones en tiempo de ejecución
 */
import java.lang.annotation.*;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Test {
    String descripcion() default "";
    int prioridad() default 0;
}

class SuitePruebas {
    @Test(descripcion = "Prueba básica", prioridad = 1)
    public void prueba1() {
        System.out.println("Ejecutando prueba 1");
    }
    
    @Test(descripcion = "Prueba avanzada", prioridad = 2)
    public void prueba2() {
        System.out.println("Ejecutando prueba 2");
    }
    
    public void metodoSinAnotacion() {
        System.out.println("Este método no tiene anotación");
    }
}

public class Ejemplo07_ProcesarAnotaciones {
    public static void main(String[] args) {
        Class<?> clase = SuitePruebas.class;
        
        for (Method metodo : clase.getDeclaredMethods()) {
            if (metodo.isAnnotationPresent(Test.class)) {
                Test anotacion = metodo.getAnnotation(Test.class);
                System.out.println("Método: " + metodo.getName());
                System.out.println("  Descripción: " + anotacion.descripcion());
                System.out.println("  Prioridad: " + anotacion.prioridad());
                System.out.println();
            }
        }
    }
}


