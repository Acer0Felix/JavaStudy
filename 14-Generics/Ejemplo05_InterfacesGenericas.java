/**
 * Ejemplo 5: Interfaces Genéricas
 * Interfaces con tipos genéricos
 */
interface Almacenable<T> {
    void guardar(T elemento);
    T recuperar();
}

class Almacen<T> implements Almacenable<T> {
    private T elemento;
    
    @Override
    public void guardar(T elemento) {
        this.elemento = elemento;
    }
    
    @Override
    public T recuperar() {
        return elemento;
    }
}

public class Ejemplo05_InterfacesGenericas {
    public static void main(String[] args) {
        Almacenable<String> almacenString = new Almacen<>();
        almacenString.guardar("Datos importantes");
        System.out.println(almacenString.recuperar());
        
        Almacenable<Integer> almacenInt = new Almacen<>();
        almacenInt.guardar(100);
        System.out.println(almacenInt.recuperar());
    }
}


