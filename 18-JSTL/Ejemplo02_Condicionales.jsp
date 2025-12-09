<%-- Ejemplo 2: Condicionales JSTL --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Condicionales JSTL</title>
</head>
<body>
    <h1>Condicionales en JSTL</h1>
    
    <c:set var="edad" value="20" />
    <c:set var="tieneLicencia" value="true" />
    
    <%-- c:if - Condición simple --%>
    <h2>c:if</h2>
    <c:if test="${edad >= 18}">
        <p>Es mayor de edad</p>
    </c:if>
    
    <%-- c:choose, c:when, c:otherwise - Switch --%>
    <h2>c:choose</h2>
    <c:choose>
        <c:when test="${edad < 18}">
            <p>Es menor de edad</p>
        </c:when>
        <c:when test="${edad >= 18 && edad < 65}">
            <p>Es adulto</p>
        </c:when>
        <c:otherwise>
            <p>Es adulto mayor</p>
        </c:otherwise>
    </c:choose>
    
    <%-- Condición con operadores lógicos --%>
    <h2>Operadores Lógicos</h2>
    <c:if test="${edad >= 18 && tieneLicencia}">
        <p>Puede conducir</p>
    </c:if>
    
    <c:if test="${edad < 18 || !tieneLicencia}">
        <p>No puede conducir</p>
    </c:if>
</body>
</html>


