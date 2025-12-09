<%-- Ejemplo 4: Tags de URL JSTL --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>URL Tags JSTL</title>
</head>
<body>
    <h1>Tags de URL en JSTL</h1>
    
    <%-- c:url - Construir URL --%>
    <h2>c:url</h2>
    <c:url var="miUrl" value="/servlet">
        <c:param name="id" value="123" />
        <c:param name="nombre" value="Juan" />
    </c:url>
    <p>URL generada: <a href="${miUrl}">${miUrl}</a></p>
    
    <%-- c:import - Importar recurso --%>
    <h2>c:import</h2>
    <c:import url="header.jsp" />
    
    <%-- c:redirect - Redirigir --%>
    <%
        String accion = request.getParameter("accion");
        if ("redirect".equals(accion)) {
    %>
        <c:redirect url="/otraPagina.jsp" />
    <%
        }
    %>
    
    <h2>Ejemplo de Redirect</h2>
    <a href="?accion=redirect">Hacer Redirect</a>
    
    <%-- c:param - Parámetros --%>
    <h2>c:param</h2>
    <c:url var="urlConParametros" value="/servlet">
        <c:param name="accion" value="listar" />
        <c:param name="categoria" value="electronica" />
    </c:url>
    <p><a href="${urlConParametros}">URL con parámetros</a></p>
</body>
</html>


