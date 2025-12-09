<%-- Ejemplo 7: Expression Language (EL) --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Expression Language</title>
</head>
<body>
    <h1>Expression Language (EL)</h1>
    
    <%
        // Establecer atributos para EL
        request.setAttribute("nombre", "María");
        request.setAttribute("edad", 30);
        session.setAttribute("usuario", "admin");
        application.setAttribute("appName", "Mi Aplicación");
    %>
    
    <h2>Acceso a Atributos</h2>
    <p>Nombre (request): ${nombre}</p>
    <p>Edad (request): ${edad}</p>
    <p>Usuario (session): ${sessionScope.usuario}</p>
    <p>Aplicación (application): ${applicationScope.appName}</p>
    
    <h2>Operadores</h2>
    <p>¿Edad > 25? ${edad > 25}</p>
    <p>¿Nombre == "María"? ${nombre == "María"}</p>
    <p>¿Nombre != null? ${nombre != null}</p>
    <p>¿Nombre vacío? ${empty nombre}</p>
    
    <h2>Operaciones Aritméticas</h2>
    <p>Edad + 5: ${edad + 5}</p>
    <p>Edad * 2: ${edad * 2}</p>
    
    <h2>Acceso a Propiedades</h2>
    <%
        java.util.Map<String, String> datos = new java.util.HashMap<>();
        datos.put("ciudad", "Madrid");
        datos.put("pais", "España");
        request.setAttribute("datos", datos);
    %>
    <p>Ciudad: ${datos.ciudad}</p>
    <p>País: ${datos["pais"]}</p>
    
    <h2>Operador Ternario</h2>
    <p>Estado: ${edad >= 18 ? "Mayor de edad" : "Menor de edad"}</p>
</body>
</html>


