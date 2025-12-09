/**
 * Ejemplo 9: Servlet Listeners
 * Escuchar eventos del ciclo de vida
 */
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class Ejemplo09_Listener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=== Aplicación iniciada ===");
        System.out.println("Context Path: " + sce.getServletContext().getContextPath());
        
        // Inicializar recursos
        sce.getServletContext().setAttribute("inicio", System.currentTimeMillis());
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== Aplicación detenida ===");
        
        // Limpiar recursos
        Long inicio = (Long) sce.getServletContext().getAttribute("inicio");
        if (inicio != null) {
            long tiempoActivo = System.currentTimeMillis() - inicio;
            System.out.println("Tiempo activo: " + tiempoActivo + " ms");
        }
    }
}


