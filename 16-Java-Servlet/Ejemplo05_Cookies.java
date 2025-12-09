/**
 * Ejemplo 5: Cookies
 * Usar cookies para almacenar información en el cliente
 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Ejemplo05_Cookies extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String nombre = request.getParameter("nombre");
        
        if (nombre != null && !nombre.isEmpty()) {
            Cookie cookie = new Cookie("nombreUsuario", nombre);
            cookie.setMaxAge(3600); // 1 hora
            response.addCookie(cookie);
        }
        
        // Leer cookies
        Cookie[] cookies = request.getCookies();
        String nombreUsuario = null;
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("nombreUsuario")) {
                    nombreUsuario = cookie.getValue();
                    break;
                }
            }
        }
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Cookies</title></head>");
        out.println("<body>");
        out.println("<h1>Manejo de Cookies</h1>");
        
        if (nombreUsuario != null) {
            out.println("<p>Bienvenido de nuevo, " + nombreUsuario + "!</p>");
        } else {
            out.println("<form method='GET'>");
            out.println("Nombre: <input type='text' name='nombre'><br>");
            out.println("<input type='submit' value='Guardar en Cookie'>");
            out.println("</form>");
        }
        
        out.println("</body></html>");
    }
}


