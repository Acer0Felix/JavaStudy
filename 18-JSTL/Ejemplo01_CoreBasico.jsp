<%-- Ejemplo 1: JSTL Core Básico --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL Core Básico</title>
</head>
<body>
    <h1>JSTL Core - Ejemplos Básicos</h1>
    
    <%-- c:set - Establecer variable --%>
    <c:set var="nombre" value="Juan" scope="request" />
    <p>Nombre: <c:out value="${nombre}" /></p>
    
    <%-- c:out - Mostrar valor --%>
    <c:set var="edad" value="25" />
    <p>Edad: <c:out value="${edad}" /></p>
    
    <%-- c:remove - Eliminar variable --%>
    <c:remove var="nombre" scope="request" />
    <p>Nombre después de remove: <c:out value="${nombre}" default="No definido" /></p>
    
    <%-- c:catch - Manejar excepciones --%>
    <c:catch var="excepcion">
        <%
            int resultado = 10 / 0;
        %>
    </c:catch>
    <c:if test="${excepcion != null}">
        <p>Error capturado: ${excepcion.message}</p>
    </c:if>
</body>
</html>


