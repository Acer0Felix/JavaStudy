/**
 * Ejemplo 8: Clase Object
 * Todas las clases heredan de Object
 */
class MiClase {
    String nombre;
    
    MiClase(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return "MiClase{nombre='" + nombre + "'}";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MiClase miClase = (MiClase) obj;
        return nombre.equals(miClase.nombre);
    }
    
    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}

public class Ejemplo08_Object {
    public static void main(String[] args) {
        MiClase obj1 = new MiClase("Test");
        MiClase obj2 = new MiClase("Test");
        
        // Métodos heredados de Object
        System.out.println("toString(): " + obj1.toString());
        System.out.println("equals(): " + obj1.equals(obj2));
        System.out.println("hashCode(): " + obj1.hashCode());
        System.out.println("getClass(): " + obj1.getClass().getName());
    }
}


