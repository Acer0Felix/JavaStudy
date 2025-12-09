<%-- Ejemplo 3: Scriptlets --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Scriptlets</title>
</head>
<body>
    <h1>Ejemplo de Scriptlets</h1>
    
    <%-- Scriptlet: código Java --%>
    <%
        String nombre = "Juan";
        int edad = 25;
        String[] hobbies = {"Programar", "Leer", "Deportes"};
    %>
    
    <p>Nombre: <%= nombre %></p>
    <p>Edad: <%= edad %></p>
    
    <h2>Hobbies:</h2>
    <ul>
    <%
        for (String hobby : hobbies) {
            out.println("<li>" + hobby + "</li>");
        }
    %>
    </ul>
    
    <%-- Expresión condicional --%>
    <%
        if (edad >= 18) {
    %>
        <p>Es mayor de edad</p>
    <%
        } else {
    %>
        <p>Es menor de edad</p>
    <%
        }
    %>
</body>
</html>


