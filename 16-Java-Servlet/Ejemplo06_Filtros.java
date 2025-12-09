/**
 * Ejemplo 6: Filtros (Filters)
 * Interceptar y procesar requests/responses
 */
import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;

@WebFilter("/*")
public class Ejemplo06_Filtros implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Filtro inicializado");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                        FilterChain chain) throws IOException, ServletException {
        long inicio = System.currentTimeMillis();
        
        System.out.println("Filtro: Antes de procesar request");
        
        // Continuar con la cadena de filtros
        chain.doFilter(request, response);
        
        long fin = System.currentTimeMillis();
        System.out.println("Filtro: Request procesado en " + (fin - inicio) + " ms");
    }
    
    @Override
    public void destroy() {
        System.out.println("Filtro destruido");
    }
}


