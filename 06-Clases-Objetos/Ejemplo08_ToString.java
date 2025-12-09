/**
 * Ejemplo 8: Método toString()
 * Representación en String de un objeto
 */
class Producto {
    private String nombre;
    private double precio;
    private int stock;
    
    Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    
    // Sobrescribir toString()
    @Override
    public String toString() {
        return "Producto{nombre='" + nombre + "', precio=$" + precio + ", stock=" + stock + "}";
    }
    
    // Sin toString personalizado, se usaría la versión de Object
}

class ProductoSimple {
    private String nombre;
    
    ProductoSimple(String nombre) {
        this.nombre = nombre;
    }
    // No tiene toString personalizado
}

public class Ejemplo08_ToString {
    public static void main(String[] args) {
        Producto producto = new Producto("Laptop", 999.99, 10);
        System.out.println(producto); // Llama automáticamente a toString()
        System.out.println(producto.toString()); // Explícito
        
        ProductoSimple simple = new ProductoSimple("Mouse");
        System.out.println(simple); // Usa toString() de Object (nombre de clase + hash)
    }
}


