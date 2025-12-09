<%-- Ejemplo 7: JSTL Functions --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL Functions</title>
</head>
<body>
    <h1>JSTL Functions</h1>
    
    <c:set var="texto" value="  Hola Mundo Java  " />
    <c:set var="frase" value="Java es un lenguaje de programación" />
    
    <%-- Funciones de String --%>
    <h2>Funciones de String</h2>
    <p>Texto original: "${texto}"</p>
    <p>Length: ${fn:length(texto)}</p>
    <p>ToUpperCase: ${fn:toUpperCase(texto)}</p>
    <p>ToLowerCase: ${fn:toLowerCase(texto)}</p>
    <p>Trim: "${fn:trim(texto)}"</p>
    <p>Substring (0-4): ${fn:substring(texto, 0, 4)}</p>
    <p>Replace: ${fn:replace(frase, "Java", "Python")}</p>
    
    <%-- Funciones de búsqueda --%>
    <h2>Búsqueda</h2>
    <p>Contains "Mundo": ${fn:contains(texto, "Mundo")}</p>
    <p>StartsWith "Hola": ${fn:startsWith(texto, "Hola")}</p>
    <p>EndsWith "Java": ${fn:endsWith(texto, "Java")}</p>
    <p>IndexOf "Mundo": ${fn:indexOf(texto, "Mundo")}</p>
    
    <%-- Funciones de array/colección --%>
    <h2>Arrays y Colecciones</h2>
    <c:set var="palabras" value="${fn:split(frase, ' ')}" />
    <p>Palabras: 
        <c:forEach var="palabra" items="${palabras}">
            ${palabra} 
        </c:forEach>
    </p>
    <p>Join: ${fn:join(palabras, "-")}</p>
    
    <%-- Escape XML --%>
    <h2>Escape</h2>
    <c:set var="html" value="<script>alert('XSS')</script>" />
    <p>Sin escape: ${html}</p>
    <p>Con escape: ${fn:escapeXml(html)}</p>
</body>
</html>


