<%-- Ejemplo 6: Action Tags --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Action Tags</title>
</head>
<body>
    <h1>Action Tags en JSP</h1>
    
    <%-- jsp:include --%>
    <h2>Include</h2>
    <jsp:include page="header.jsp" />
    
    <%-- jsp:forward --%>
    <%
        String accion = request.getParameter("accion");
        if ("forward".equals(accion)) {
    %>
        <jsp:forward page="otraPagina.jsp" />
    <%
        }
    %>
    
    <%-- jsp:useBean --%>
    <h2>JavaBean</h2>
    <jsp:useBean id="persona" class="com.ejemplo.Persona" scope="request">
        <jsp:setProperty name="persona" property="nombre" value="Juan" />
        <jsp:setProperty name="persona" property="edad" value="25" />
    </jsp:useBean>
    
    <p>Nombre: <jsp:getProperty name="persona" property="nombre" /></p>
    <p>Edad: <jsp:getProperty name="persona" property="edad" /></p>
    
    <%-- jsp:param --%>
    <jsp:include page="footer.jsp">
        <jsp:param name="version" value="1.0" />
    </jsp:include>
</body>
</html>


