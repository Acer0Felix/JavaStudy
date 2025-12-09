/**
 * Ejemplo 2: Constructores
 * Métodos especiales para inicializar objetos
 */
class Estudiante {
    String nombre;
    int edad;
    String curso;
    
    // Constructor sin parámetros
    Estudiante() {
        nombre = "Sin nombre";
        edad = 0;
        curso = "Sin curso";
    }
    
    // Constructor con parámetros
    Estudiante(String nombre, int edad, String curso) {
        this.nombre = nombre;
        this.edad = edad;
        this.curso = curso;
    }
    
    void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + ", " + edad + " años, Curso: " + curso);
    }
}

public class Ejemplo02_Constructores {
    public static void main(String[] args) {
        Estudiante est1 = new Estudiante();
        est1.mostrarInfo();
        
        Estudiante est2 = new Estudiante("Ana", 20, "Java");
        est2.mostrarInfo();
    }
}


