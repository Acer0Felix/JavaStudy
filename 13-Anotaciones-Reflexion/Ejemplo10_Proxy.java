/**
 * Ejemplo 10: Proxy Dinámico
 * Crear proxies dinámicos con reflexión
 */
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

interface Servicio {
    void ejecutar();
}

class ServicioReal implements Servicio {
    @Override
    public void ejecutar() {
        System.out.println("Ejecutando servicio real");
    }
}

class LoggingHandler implements InvocationHandler {
    private Object objetivo;
    
    LoggingHandler(Object objetivo) {
        this.objetivo = objetivo;
    }
    
    @Override
    public Object invoke(Object proxy, Method metodo, Object[] args) throws Throwable {
        System.out.println("Antes de ejecutar: " + metodo.getName());
        Object resultado = metodo.invoke(objetivo, args);
        System.out.println("Después de ejecutar: " + metodo.getName());
        return resultado;
    }
}

public class Ejemplo10_Proxy {
    public static void main(String[] args) {
        ServicioReal servicioReal = new ServicioReal();
        
        Servicio proxy = (Servicio) Proxy.newProxyInstance(
            Servicio.class.getClassLoader(),
            new Class[]{Servicio.class},
            new LoggingHandler(servicioReal)
        );
        
        proxy.ejecutar();
    }
}


