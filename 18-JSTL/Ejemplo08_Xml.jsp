<%-- Ejemplo 8: JSTL XML --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="x" uri="http://java.sun.com/jsp/jstl/xml" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL XML</title>
</head>
<body>
    <h1>JSTL XML</h1>
    
    <%-- XML de ejemplo --%>
    <c:set var="xmlData">
        <usuarios>
            <usuario id="1">
                <nombre>Ana</nombre>
                <email>ana@example.com</email>
            </usuario>
            <usuario id="2">
                <nombre>Luis</nombre>
                <email>luis@example.com</email>
            </usuario>
        </usuarios>
    </c:set>
    
    <%-- Parsear XML --%>
    <x:parse var="doc" xml="${xmlData}" />
    
    <%-- Acceder a elementos XML --%>
    <h2>Usuarios</h2>
    <x:forEach select="$doc/usuarios/usuario" var="usuario">
        <p>
            ID: <x:out select="$usuario/@id" /><br>
            Nombre: <x:out select="$usuario/nombre" /><br>
            Email: <x:out select="$usuario/email" />
        </p>
    </x:forEach>
    
    <%-- Condicionales en XML --%>
    <h2>Filtrado</h2>
    <x:if select="$doc/usuarios/usuario[@id='1']">
        <p>Usuario con ID 1 encontrado</p>
    </x:if>
    
    <%-- Transformar con XSLT --%>
    <c:set var="xslt">
        <xsl:stylesheet version="1.0">
            <xsl:template match="/">
                <html><body>
                    <xsl:for-each select="usuarios/usuario">
                        <p><xsl:value-of select="nombre" /></p>
                    </xsl:for-each>
                </body></html>
            </xsl:template>
        </xsl:stylesheet>
    </c:set>
    
    <x:transform xml="${xmlData}" xslt="${xslt}" />
</body>
</html>


