<%-- Ejemplo 2: Directivas JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8" import="java.util.*, java.text.*" 
    errorPage="error.jsp" session="true" buffer="8kb" %>
<%@ page isELIgnored="false" %>
<%@ page isThreadSafe="true" %>

<!DOCTYPE html>
<html>
<head>
    <title>Directivas JSP</title>
</head>
<body>
    <h1>Ejemplo de Directivas</h1>
    <p>Esta página muestra el uso de directivas JSP</p>
    
    <%-- Directiva include --%>
    <%@ include file="header.jsp" %>
    
    <p>Contenido principal</p>
    
    <%@ include file="footer.jsp" %>
</body>
</html>


