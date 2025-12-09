/**
 * Ejemplo 2: Métodos GET y POST
 * Manejar diferentes tipos de peticiones HTTP
 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Ejemplo02_ServletGetPost extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>GET Request</title></head>");
        out.println("<body>");
        out.println("<h1>Método GET</h1>");
        out.println("<p>Esta es una petición GET</p>");
        out.println("<form method='POST'>");
        out.println("<input type='submit' value='Enviar POST'>");
        out.println("</form>");
        out.println("</body></html>");
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>POST Request</title></head>");
        out.println("<body>");
        out.println("<h1>Método POST</h1>");
        out.println("<p>Esta es una petición POST</p>");
        out.println("<a href='Ejemplo02_ServletGetPost'>Volver</a>");
        out.println("</body></html>");
    }
}


