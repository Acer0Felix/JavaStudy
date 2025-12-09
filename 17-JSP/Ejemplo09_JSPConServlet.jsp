<%-- Ejemplo 9: JSP con Servlet --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP con Servlet</title>
</head>
<body>
    <h1>Datos desde Servlet</h1>
    
    <%-- Los datos vienen del servlet --%>
    <%
        List<String> productos = (List<String>) request.getAttribute("productos");
        String mensaje = (String) request.getAttribute("mensaje");
    %>
    
    <p><%= mensaje != null ? mensaje : "Sin mensaje" %></p>
    
    <h2>Lista de Productos:</h2>
    <ul>
    <%
        if (productos != null) {
            for (String producto : productos) {
    %>
        <li><%= producto %></li>
    <%
            }
        } else {
    %>
        <li>No hay productos</li>
    <%
        }
    %>
    </ul>
    
    <h2>Formulario</h2>
    <form method="POST" action="ProductoServlet">
        <input type="text" name="producto" placeholder="Nuevo producto">
        <input type="submit" value="Agregar">
    </form>
</body>
</html>


