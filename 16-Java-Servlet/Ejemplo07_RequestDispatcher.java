/**
 * Ejemplo 7: RequestDispatcher
 * Redirigir o incluir otros recursos
 */
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Ejemplo07_RequestDispatcher extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        if ("forward".equals(accion)) {
            // Forward: transfiere el control a otro servlet/JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/otroServlet");
            dispatcher.forward(request, response);
        } else if ("include".equals(accion)) {
            // Include: incluye el contenido de otro recurso
            RequestDispatcher dispatcher = request.getRequestDispatcher("/header.jsp");
            dispatcher.include(request, response);
            
            response.getWriter().println("<h1>Contenido principal</h1>");
            
            dispatcher = request.getRequestDispatcher("/footer.jsp");
            dispatcher.include(request, response);
        } else if ("redirect".equals(accion)) {
            // Redirect: redirección HTTP
            response.sendRedirect("http://www.google.com");
        } else {
            response.getWriter().println("<!DOCTYPE html>");
            response.getWriter().println("<html><body>");
            response.getWriter().println("<h1>RequestDispatcher</h1>");
            response.getWriter().println("<a href='?accion=forward'>Forward</a><br>");
            response.getWriter().println("<a href='?accion=include'>Include</a><br>");
            response.getWriter().println("<a href='?accion=redirect'>Redirect</a>");
            response.getWriter().println("</body></html>");
        }
    }
}


