/**
 * Ejemplo 9: Interfaces Marcadoras
 * Interfaces sin métodos (marcadores)
 */
interface Serializable {
    // Interface marcadora - no tiene métodos
}

interface Cloneable {
    // Interface marcadora
}

class Documento implements Serializable, Cloneable {
    String contenido;
    
    Documento(String contenido) {
        this.contenido = contenido;
    }
    
    void verificarTipo(Object obj) {
        if (obj instanceof Serializable) {
            System.out.println("El objeto es serializable");
        }
        if (obj instanceof Cloneable) {
            System.out.println("El objeto es clonable");
        }
    }
}

public class Ejemplo09_Marcadores {
    public static void main(String[] args) {
        Documento doc = new Documento("Contenido del documento");
        doc.verificarTipo(doc);
    }
}


