/**
 * Ejemplo 9: equals() y hashCode()
 * Comparación de objetos
 */
class Persona {
    private String nombre;
    private int edad;
    
    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    // Sobrescribir equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Persona persona = (Persona) obj;
        return edad == persona.edad && nombre.equals(persona.nombre);
    }
    
    // Sobrescribir hashCode() (debe ser consistente con equals)
    @Override
    public int hashCode() {
        return nombre.hashCode() * 31 + edad;
    }
    
    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}

public class Ejemplo09_EqualsHashCode {
    public static void main(String[] args) {
        Persona p1 = new Persona("Juan", 25);
        Persona p2 = new Persona("Juan", 25);
        Persona p3 = new Persona("María", 30);
        
        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p3: " + p3);
        
        System.out.println("\np1 == p2: " + (p1 == p2)); // false (diferentes objetos)
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // true (mismo contenido)
        System.out.println("p1.equals(p3): " + p1.equals(p3)); // false
        
        System.out.println("\nHash codes:");
        System.out.println("p1.hashCode(): " + p1.hashCode());
        System.out.println("p2.hashCode(): " + p2.hashCode());
        System.out.println("p3.hashCode(): " + p3.hashCode());
    }
}


