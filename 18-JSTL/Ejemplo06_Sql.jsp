<%-- Ejemplo 6: JSTL SQL (No recomendado en producción) --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sql" uri="http://java.sun.com/jsp/jstl/sql" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSTL SQL</title>
</head>
<body>
    <h1>JSTL SQL (Solo para ejemplos)</h1>
    
    <%-- NOTA: JSTL SQL no se recomienda en producción --%>
    <%-- Usar JDBC o JPA en su lugar --%>
    
    <%-- Configurar DataSource --%>
    <sql:setDataSource var="dataSource"
        driver="com.mysql.jdbc.Driver"
        url="jdbc:mysql://localhost:3306/mydb"
        user="usuario"
        password="password" />
    
    <%-- Ejecutar query --%>
    <sql:query var="resultado" dataSource="${dataSource}">
        SELECT * FROM usuarios WHERE activo = ?
        <sql:param value="1" />
    </sql:query>
    
    <%-- Mostrar resultados --%>
    <table border="1">
        <tr>
            <c:forEach var="columnName" items="${resultado.columnNames}">
                <th>${columnName}</th>
            </c:forEach>
        </tr>
        <c:forEach var="row" items="${resultado.rows}">
            <tr>
                <td>${row.id}</td>
                <td>${row.nombre}</td>
                <td>${row.email}</td>
            </tr>
        </c:forEach>
    </table>
    
    <%-- Insertar datos --%>
    <sql:update dataSource="${dataSource}">
        INSERT INTO usuarios (nombre, email) VALUES (?, ?)
        <sql:param value="Nuevo Usuario" />
        <sql:param value="nuevo@example.com" />
    </sql:update>
</body>
</html>


