/**
 * Ejemplo 3: Palabra clave 'this'
 * Referencia al objeto actual
 */
class Libro {
    String titulo;
    String autor;
    int paginas;
    
    Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;  // this.titulo se refiere al atributo
        this.autor = autor;     // titulo es el parámetro
        this.paginas = paginas;
    }
    
    void mostrarInfo() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Páginas: " + this.paginas);
    }
    
    Libro copiar() {
        return this; // Retorna la referencia al objeto actual
    }
}

public class Ejemplo03_This {
    public static void main(String[] args) {
        Libro libro = new Libro("Java Básico", "Autor X", 300);
        libro.mostrarInfo();
    }
}


