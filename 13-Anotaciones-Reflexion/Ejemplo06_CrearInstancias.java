/**
 * Ejemplo 6: Crear Instancias con Reflexión
 * Instanciar objetos dinámicamente
 */
import java.lang.reflect.Constructor;

class Producto {
    private String nombre;
    private double precio;
    
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    
    @Override
    public String toString() {
        return "Producto{nombre='" + nombre + "', precio=" + precio + "}";
    }
}

public class Ejemplo06_CrearInstancias {
    public static void main(String[] args) {
        try {
            Class<?> clase = Producto.class;
            
            // Obtener constructor
            Constructor<?> constructor = clase.getConstructor(String.class, double.class);
            
            // Crear instancia
            Producto producto = (Producto) constructor.newInstance("Laptop", 999.99);
            System.out.println(producto);
            
            // Crear instancia sin parámetros (si existe)
            try {
                Constructor<?> constructorVacio = clase.getConstructor();
                Producto producto2 = (Producto) constructorVacio.newInstance();
                System.out.println(producto2);
            } catch (NoSuchMethodException e) {
                System.out.println("No hay constructor sin parámetros");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


