<%-- Ejemplo 8: Custom Tags --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="mi" uri="/WEB-INF/tags/custom.tld" %>
<!DOCTYPE html>
<html>
<head>
    <title>Custom Tags</title>
</head>
<body>
    <h1>Custom Tags</h1>
    
    <%-- Ejemplo de uso de custom tag --%>
    <mi:saludo nombre="Juan" />
    
    <mi:fecha formato="dd/MM/yyyy" />
    
    <mi:repetir veces="3">
        <p>Este texto se repite</p>
    </mi:repetir>
</body>
</html>


