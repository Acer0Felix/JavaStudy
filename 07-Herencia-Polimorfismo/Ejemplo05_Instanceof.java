/**
 * Ejemplo 5: Operador instanceof
 * Verificar el tipo de un objeto
 */
class Empleado {
    String nombre;
    
    Empleado(String nombre) {
        this.nombre = nombre;
    }
}

class Gerente extends Empleado {
    Gerente(String nombre) {
        super(nombre);
    }
    
    void gestionar() {
        System.out.println(nombre + " está gestionando");
    }
}

class Desarrollador extends Empleado {
    Desarrollador(String nombre) {
        super(nombre);
    }
    
    void programar() {
        System.out.println(nombre + " está programando");
    }
}

public class Ejemplo05_Instanceof {
    public static void procesarEmpleado(Empleado emp) {
        System.out.println("Procesando: " + emp.nombre);
        
        if (emp instanceof Gerente) {
            Gerente gerente = (Gerente) emp; // Casting
            gerente.gestionar();
        } else if (emp instanceof Desarrollador) {
            Desarrollador dev = (Desarrollador) emp;
            dev.programar();
        }
    }
    
    public static void main(String[] args) {
        Empleado emp1 = new Gerente("Ana");
        Empleado emp2 = new Desarrollador("Luis");
        
        procesarEmpleado(emp1);
        procesarEmpleado(emp2);
        
        System.out.println("\nVerificaciones:");
        System.out.println("emp1 instanceof Gerente: " + (emp1 instanceof Gerente));
        System.out.println("emp1 instanceof Empleado: " + (emp1 instanceof Empleado));
    }
}


