/**
 * Ejemplo 10: Servlet Avanzado
 * Ejemplo completo con múltiples características
 */
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ServletAvanzado", urlPatterns = {"/avanzado"})
public class Ejemplo10_ServletAvanzado extends HttpServlet {
    
    @Override
    public void init() throws ServletException {
        System.out.println("Servlet inicializado");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesarRequest(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesarRequest(request, response);
    }
    
    private void procesarRequest(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        HttpSession session = request.getSession();
        String usuario = (String) session.getAttribute("usuario");
        
        if (usuario == null) {
            usuario = request.getParameter("usuario");
            if (usuario != null && !usuario.isEmpty()) {
                session.setAttribute("usuario", usuario);
            }
        }
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Servlet Avanzado</title></head>");
        out.println("<body>");
        out.println("<h1>Servlet Avanzado</h1>");
        
        if (usuario != null) {
            out.println("<p>Usuario: " + usuario + "</p>");
        } else {
            out.println("<form method='POST'>");
            out.println("Usuario: <input type='text' name='usuario'><br>");
            out.println("<input type='submit' value='Iniciar Sesión'>");
            out.println("</form>");
        }
        
        out.println("<p>Fecha/Hora: " + new Date() + "</p>");
        out.println("<p>Método: " + request.getMethod() + "</p>");
        out.println("<p>URI: " + request.getRequestURI() + "</p>");
        out.println("<p>Session ID: " + session.getId() + "</p>");
        
        out.println("</body></html>");
    }
    
    @Override
    public void destroy() {
        System.out.println("Servlet destruido");
    }
}


