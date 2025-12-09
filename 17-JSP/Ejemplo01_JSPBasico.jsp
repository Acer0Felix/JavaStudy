<%-- Ejemplo 1: JSP Básico --%>
<%-- Página JSP simple con HTML y código Java --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Básico</title>
</head>
<body>
    <h1>Mi Primera Página JSP</h1>
    <p>Fecha y hora actual: <%= new java.util.Date() %></p>
    <p>Servidor: <%= application.getServerInfo() %></p>
</body>
</html>


