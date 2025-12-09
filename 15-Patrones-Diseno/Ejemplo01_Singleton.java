/**
 * Ejemplo 1: Patrón Singleton
 * Garantizar una sola instancia de una clase
 */
class Singleton {
    private static Singleton instancia;
    
    private Singleton() {
        System.out.println("Instancia Singleton creada");
    }
    
    public static Singleton getInstancia() {
        if (instancia == null) {
            instancia = new Singleton();
        }
        return instancia;
    }
    
    public void operacion() {
        System.out.println("Operación del Singleton");
    }
}

// Singleton thread-safe (Java 5+)
class SingletonThreadSafe {
    private static volatile SingletonThreadSafe instancia;
    
    private SingletonThreadSafe() {}
    
    public static SingletonThreadSafe getInstancia() {
        if (instancia == null) {
            synchronized (SingletonThreadSafe.class) {
                if (instancia == null) {
                    instancia = new SingletonThreadSafe();
                }
            }
        }
        return instancia;
    }
}

public class Ejemplo01_Singleton {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstancia();
        Singleton s2 = Singleton.getInstancia();
        
        System.out.println("¿Misma instancia? " + (s1 == s2));
        s1.operacion();
    }
}


