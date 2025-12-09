<%-- Ejemplo 10: JSTL Avanzado --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL Avanzado</title>
    <style>
        .activo { color: green; }
        .inactivo { color: red; }
        .paginacion { margin: 20px 0; }
        .paginacion a { padding: 5px 10px; margin: 0 2px; text-decoration: none; border: 1px solid #ddd; }
    </style>
</head>
<body>
    <h1>JSTL Avanzado - Ejemplo Completo</h1>
    
    <%
        // Datos complejos
        List<Map<String, Object>> usuarios = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            Map<String, Object> user = new HashMap<>();
            user.put("id", i);
            user.put("nombre", "Usuario " + i);
            user.put("email", "user" + i + "@example.com");
            user.put("activo", i % 2 == 0);
            user.put("fechaRegistro", new Date(System.currentTimeMillis() - i * 86400000L));
            usuarios.add(user);
        }
        request.setAttribute("usuarios", usuarios);
        
        // Paginación
        int pagina = request.getParameter("pagina") != null ? 
            Integer.parseInt(request.getParameter("pagina")) : 1;
        int elementosPorPagina = 5;
        request.setAttribute("pagina", pagina);
        request.setAttribute("elementosPorPagina", elementosPorPagina);
    %>
    
    <h2>Lista de Usuarios (Paginada)</h2>
    
    <%-- Paginación --%>
    <c:set var="totalPaginas" value="${fn:length(usuarios) / elementosPorPagina}" />
    <c:set var="inicio" value="${(pagina - 1) * elementosPorPagina}" />
    <c:set var="fin" value="${inicio + elementosPorPagina}" />
    
    <table border="1" style="width: 100%;">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Email</th>
            <th>Estado</th>
            <th>Fecha Registro</th>
        </tr>
        <c:forEach var="usuario" items="${usuarios}" begin="${inicio}" end="${fin - 1}">
            <tr>
                <td>${usuario.id}</td>
                <td>${fn:toUpperCase(usuario.nombre)}</td>
                <td>${usuario.email}</td>
                <td class="${usuario.activo ? 'activo' : 'inactivo'}">
                    <c:choose>
                        <c:when test="${usuario.activo}">✓ Activo</c:when>
                        <c:otherwise>✗ Inactivo</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <fmt:formatDate value="${usuario.fechaRegistro}" 
                                  pattern="dd/MM/yyyy HH:mm" />
                </td>
            </tr>
        </c:forEach>
    </table>
    
    <%-- Controles de paginación --%>
    <div class="paginacion">
        <c:if test="${pagina > 1}">
            <a href="?pagina=${pagina - 1}">Anterior</a>
        </c:if>
        
        <c:forEach var="i" begin="1" end="${fn:length(usuarios) / elementosPorPagina + 1}">
            <c:if test="${i == pagina}">
                <strong>${i}</strong>
            </c:if>
            <c:if test="${i != pagina}">
                <a href="?pagina=${i}">${i}</a>
            </c:if>
        </c:forEach>
        
        <c:if test="${pagina < totalPaginas}">
            <a href="?pagina=${pagina + 1}">Siguiente</a>
        </c:if>
    </div>
    
    <h2>Filtros</h2>
    <form method="GET">
        <label>Buscar: <input type="text" name="buscar" value="${param.buscar}" /></label>
        <input type="submit" value="Buscar" />
    </form>
    
    <c:if test="${not empty param.buscar}">
        <p>Resultados para: <strong>${fn:escapeXml(param.buscar)}</strong></p>
    </c:if>
</body>
</html>


