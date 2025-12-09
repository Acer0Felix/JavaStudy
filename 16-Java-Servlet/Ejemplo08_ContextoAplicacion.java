/**
 * Ejemplo 8: ServletContext
 * Compartir datos a nivel de aplicación
 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Ejemplo08_ContextoAplicacion extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        ServletContext context = getServletContext();
        
        // Obtener o establecer atributos de aplicación
        Integer visitas = (Integer) context.getAttribute("visitasTotales");
        if (visitas == null) {
            visitas = 1;
        } else {
            visitas++;
        }
        context.setAttribute("visitasTotales", visitas);
        
        // Obtener parámetros de inicialización
        String nombreApp = context.getInitParameter("nombreAplicacion");
        if (nombreApp == null) {
            nombreApp = "Aplicación Web";
        }
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Contexto</title></head>");
        out.println("<body>");
        out.println("<h1>ServletContext</h1>");
        out.println("<p>Nombre de la aplicación: " + nombreApp + "</p>");
        out.println("<p>Visitas totales: " + visitas + "</p>");
        out.println("<p>Context Path: " + context.getContextPath() + "</p>");
        out.println("</body></html>");
    }
}


