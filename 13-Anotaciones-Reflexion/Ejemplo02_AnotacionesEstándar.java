/**
 * Ejemplo 2: Anotaciones Estándar
 * Anotaciones predefinidas de Java
 */
class EjemploAnotaciones {
    @Override
    public String toString() {
        return "Ejemplo";
    }
    
    @Deprecated
    public void metodoViejo() {
        System.out.println("Método deprecado");
    }
    
    @SuppressWarnings("unused")
    private int variableNoUsada = 10;
    
    @SafeVarargs
    public final <T> void metodoSeguro(T... args) {
        System.out.println("Método seguro con varargs");
    }
}

public class Ejemplo02_AnotacionesEstándar {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        EjemploAnotaciones obj = new EjemploAnotaciones();
        obj.metodoViejo(); // Advertencia suprimida
    }
}


