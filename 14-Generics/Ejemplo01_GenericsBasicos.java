/**
 * Ejemplo 1: Generics Básicos
 * Clases y métodos genéricos
 */
class Caja<T> {
    private T contenido;
    
    public void setContenido(T contenido) {
        this.contenido = contenido;
    }
    
    public T getContenido() {
        return contenido;
    }
}

public class Ejemplo01_GenericsBasicos {
    public static void main(String[] args) {
        Caja<String> cajaString = new Caja<>();
        cajaString.setContenido("Hola");
        System.out.println(cajaString.getContenido());
        
        Caja<Integer> cajaInt = new Caja<>();
        cajaInt.setContenido(42);
        System.out.println(cajaInt.getContenido());
        
        Caja<Double> cajaDouble = new Caja<>();
        cajaDouble.setContenido(3.14);
        System.out.println(cajaDouble.getContenido());
    }
}


