/**
 * Ejemplo 4: Manejo de Sesiones
 * Usar HttpSession para mantener estado
 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Ejemplo04_Session extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        HttpSession session = request.getSession();
        Integer contador = (Integer) session.getAttribute("contador");
        
        if (contador == null) {
            contador = 1;
        } else {
            contador++;
        }
        
        session.setAttribute("contador", contador);
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Sesión</title></head>");
        out.println("<body>");
        out.println("<h1>Manejo de Sesiones</h1>");
        out.println("<p>ID de Sesión: " + session.getId() + "</p>");
        out.println("<p>Visitas: " + contador + "</p>");
        out.println("<a href='Ejemplo04_Session'>Recargar</a>");
        out.println("</body></html>");
    }
}


