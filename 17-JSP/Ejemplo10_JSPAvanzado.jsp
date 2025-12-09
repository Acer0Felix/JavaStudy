<%-- Ejemplo 10: JSP Avanzado --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.text.SimpleDateFormat" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Avanzado</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
    </style>
</head>
<body>
    <h1>JSP Avanzado - Ejemplo Completo</h1>
    
    <%
        // Simular datos de base de datos
        List<Map<String, Object>> usuarios = new ArrayList<>();
        Map<String, Object> user1 = new HashMap<>();
        user1.put("id", 1);
        user1.put("nombre", "Ana");
        user1.put("email", "ana@example.com");
        user1.put("activo", true);
        usuarios.add(user1);
        
        Map<String, Object> user2 = new HashMap<>();
        user2.put("id", 2);
        user2.put("nombre", "Luis");
        user2.put("email", "luis@example.com");
        user2.put("activo", false);
        usuarios.add(user2);
        
        request.setAttribute("usuarios", usuarios);
    %>
    
    <h2>Lista de Usuarios</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Email</th>
            <th>Estado</th>
        </tr>
        <c:forEach var="usuario" items="${usuarios}">
            <tr>
                <td>${usuario.id}</td>
                <td>${usuario.nombre}</td>
                <td>${usuario.email}</td>
                <td>
                    <c:choose>
                        <c:when test="${usuario.activo}">
                            <span style="color: green;">Activo</span>
                        </c:when>
                        <c:otherwise>
                            <span style="color: red;">Inactivo</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
    
    <h2>Información del Sistema</h2>
    <p>Fecha/Hora: <%= new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()) %></p>
    <p>Session ID: ${pageContext.session.id}</p>
    <p>Context Path: ${pageContext.request.contextPath}</p>
</body>
</html>


