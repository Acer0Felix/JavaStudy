/**
 * Ejemplo 5: Modificadores de Acceso
 * public, private, protected, package-private
 */
class Modificadores {
    public int publico = 1;           // Accesible desde cualquier lugar
    private int privado = 2;          // Solo accesible dentro de la clase
    protected int protegido = 3;      // Accesible en la clase y subclases
    int paquete = 4;                  // Accesible en el mismo paquete
    
    public void metodoPublico() {
        System.out.println("Método público");
        // Puede acceder a todos los atributos
        System.out.println("Accediendo a privado: " + privado);
    }
    
    private void metodoPrivado() {
        System.out.println("Método privado");
    }
    
    protected void metodoProtegido() {
        System.out.println("Método protegido");
    }
    
    void metodoPaquete() {
        System.out.println("Método de paquete");
    }
    
    // Método público que usa método privado
    public void usarMetodoPrivado() {
        metodoPrivado();
    }
}

public class Ejemplo05_ModificadoresAcceso {
    public static void main(String[] args) {
        Modificadores obj = new Modificadores();
        
        // Acceso público
        System.out.println("Público: " + obj.publico);
        obj.metodoPublico();
        
        // No se puede acceder directamente a privado
        // System.out.println(obj.privado); // Error!
        
        // Acceso protegido y de paquete (mismo paquete)
        System.out.println("Protegido: " + obj.protegido);
        System.out.println("Paquete: " + obj.paquete);
        
        obj.usarMetodoPrivado(); // Acceso indirecto
    }
}


