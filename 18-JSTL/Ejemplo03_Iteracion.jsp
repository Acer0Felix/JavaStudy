<%-- Ejemplo 3: Iteración JSTL --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Iteración JSTL</title>
</head>
<body>
    <h1>Iteración en JSTL</h1>
    
    <%
        // Crear listas para ejemplos
        List<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Banana");
        frutas.add("Naranja");
        request.setAttribute("frutas", frutas);
        
        Map<String, String> paises = new HashMap<>();
        paises.put("ES", "España");
        paises.put("MX", "México");
        paises.put("AR", "Argentina");
        request.setAttribute("paises", paises);
    %>
    
    <%-- c:forEach - Iterar sobre colección --%>
    <h2>Lista de Frutas</h2>
    <ul>
        <c:forEach var="fruta" items="${frutas}">
            <li><c:out value="${fruta}" /></li>
        </c:forEach>
    </ul>
    
    <%-- c:forEach con índice --%>
    <h2>Frutas con Índice</h2>
    <ul>
        <c:forEach var="fruta" items="${frutas}" varStatus="status">
            <li>${status.index + 1}. ${fruta} (Iteración ${status.count})</li>
        </c:forEach>
    </ul>
    
    <%-- c:forEach sobre Map --%>
    <h2>Países</h2>
    <ul>
        <c:forEach var="pais" items="${paises}">
            <li>${pais.key}: ${pais.value}</li>
        </c:forEach>
    </ul>
    
    <%-- c:forTokens - Dividir string --%>
    <h2>Tokens</h2>
    <c:set var="colores" value="Rojo,Verde,Azul,Amarillo" />
    <ul>
        <c:forTokens items="${colores}" delims="," var="color">
            <li>${color}</li>
        </c:forTokens>
    </ul>
</body>
</html>


