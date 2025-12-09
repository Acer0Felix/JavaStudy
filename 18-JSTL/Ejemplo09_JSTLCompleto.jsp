<%-- Ejemplo 9: JSTL Completo --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL Completo</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background-color: #4CAF50; color: white; }
    </style>
</head>
<body>
    <h1>Ejemplo Completo de JSTL</h1>
    
    <%
        // Simular datos
        List<Map<String, Object>> productos = new ArrayList<>();
        Map<String, Object> p1 = new HashMap<>();
        p1.put("id", 1);
        p1.put("nombre", "Laptop");
        p1.put("precio", 999.99);
        p1.put("stock", 10);
        p1.put("fecha", new Date());
        productos.add(p1);
        
        Map<String, Object> p2 = new HashMap<>();
        p2.put("id", 2);
        p2.put("nombre", "Mouse");
        p2.put("precio", 25.50);
        p2.put("stock", 0);
        p2.put("fecha", new Date());
        productos.add(p2);
        
        request.setAttribute("productos", productos);
    %>
    
    <h2>Lista de Productos</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Precio</th>
            <th>Stock</th>
            <th>Fecha</th>
            <th>Estado</th>
        </tr>
        <c:forEach var="producto" items="${productos}">
            <tr>
                <td>${producto.id}</td>
                <td>${fn:toUpperCase(producto.nombre)}</td>
                <td>
                    <fmt:formatNumber value="${producto.precio}" type="currency" currencySymbol="€" />
                </td>
                <td>${producto.stock}</td>
                <td>
                    <fmt:formatDate value="${producto.fecha}" pattern="dd/MM/yyyy" />
                </td>
                <td>
                    <c:choose>
                        <c:when test="${producto.stock > 0}">
                            <span style="color: green;">Disponible</span>
                        </c:when>
                        <c:otherwise>
                            <span style="color: red;">Agotado</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
    
    <h2>Estadísticas</h2>
    <c:set var="total" value="0" />
    <c:forEach var="producto" items="${productos}">
        <c:set var="total" value="${total + producto.precio}" />
    </c:forEach>
    <p>Total: <fmt:formatNumber value="${total}" type="currency" currencySymbol="€" /></p>
    
    <p>Total de productos: ${fn:length(productos)}</p>
</body>
</html>


