<%-- Ejemplo 5: JSTL Formatting (fmt) --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL Formatting</title>
</head>
<body>
    <h1>JSTL Formatting</h1>
    
    <c:set var="precio" value="1234.56" />
    <c:set var="fecha" value="<%= new java.util.Date() %>" />
    <c:set var="numero" value="0.85" />
    
    <%-- Formatear números --%>
    <h2>Formateo de Números</h2>
    <p>Precio: <fmt:formatNumber value="${precio}" type="currency" currencySymbol="€" /></p>
    <p>Número: <fmt:formatNumber value="${precio}" type="number" maxFractionDigits="2" /></p>
    <p>Porcentaje: <fmt:formatNumber value="${numero}" type="percent" /></p>
    
    <%-- Formatear fechas --%>
    <h2>Formateo de Fechas</h2>
    <p>Fecha corta: <fmt:formatDate value="${fecha}" type="date" dateStyle="short" /></p>
    <p>Fecha larga: <fmt:formatDate value="${fecha}" type="date" dateStyle="long" /></p>
    <p>Fecha y hora: <fmt:formatDate value="${fecha}" type="both" /></p>
    <p>Formato personalizado: <fmt:formatDate value="${fecha}" pattern="dd/MM/yyyy HH:mm" /></p>
    
    <%-- Configurar locale --%>
    <h2>Locale</h2>
    <fmt:setLocale value="es_ES" />
    <p>Precio (ES): <fmt:formatNumber value="${precio}" type="currency" /></p>
    
    <fmt:setLocale value="en_US" />
    <p>Precio (US): <fmt:formatNumber value="${precio}" type="currency" /></p>
    
    <%-- Parsear números y fechas --%>
    <h2>Parsing</h2>
    <fmt:parseNumber var="numeroParseado" value="1234.56" />
    <p>Número parseado: ${numeroParseado}</p>
    
    <fmt:parseDate var="fechaParseada" value="25/12/2023" pattern="dd/MM/yyyy" />
    <p>Fecha parseada: <fmt:formatDate value="${fechaParseada}" /></p>
</body>
</html>


