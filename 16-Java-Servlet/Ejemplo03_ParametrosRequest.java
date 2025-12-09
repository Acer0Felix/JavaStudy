/**
 * Ejemplo 3: Parámetros de Request
 * Obtener parámetros de la petición HTTP
 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Ejemplo03_ParametrosRequest extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // Obtener parámetros
        String nombre = request.getParameter("nombre");
        String edad = request.getParameter("edad");
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Parámetros</title></head>");
        out.println("<body>");
        out.println("<h1>Parámetros de la Petición</h1>");
        
        if (nombre != null && edad != null) {
            out.println("<p>Nombre: " + nombre + "</p>");
            out.println("<p>Edad: " + edad + "</p>");
        } else {
            out.println("<form method='GET'>");
            out.println("Nombre: <input type='text' name='nombre'><br>");
            out.println("Edad: <input type='text' name='edad'><br>");
            out.println("<input type='submit' value='Enviar'>");
            out.println("</form>");
        }
        
        out.println("</body></html>");
    }
}


