/**
 * Ejemplo 1: Anotaciones Básicas
 * Crear y usar anotaciones personalizadas
 */
import java.lang.annotation.*;

// Definir anotación
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MiAnotacion {
    String valor() default "default";
    int numero() default 0;
}

class MiClase {
    @MiAnotacion(valor = "Test", numero = 42)
    public void metodoAnotado() {
        System.out.println("Método con anotación");
    }
    
    @Deprecated
    public void metodoAntiguo() {
        System.out.println("Este método está deprecado");
    }
    
    @Override
    public String toString() {
        return "MiClase";
    }
}

public class Ejemplo01_AnotacionesBasicas {
    public static void main(String[] args) {
        MiClase obj = new MiClase();
        obj.metodoAnotado();
        obj.metodoAntiguo();
    }
}


