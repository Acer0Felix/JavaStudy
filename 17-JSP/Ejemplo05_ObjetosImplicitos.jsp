<%-- Ejemplo 5: Objetos Implícitos --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Objetos Implícitos</title>
</head>
<body>
    <h1>Objetos Implícitos en JSP</h1>
    
    <h2>Request</h2>
    <p>Método: <%= request.getMethod() %></p>
    <p>URI: <%= request.getRequestURI() %></p>
    <p>Protocolo: <%= request.getProtocol() %></p>
    <p>Remote Address: <%= request.getRemoteAddr() %></p>
    
    <h2>Response</h2>
    <p>Content Type: <%= response.getContentType() %></p>
    <p>Character Encoding: <%= response.getCharacterEncoding() %></p>
    
    <h2>Session</h2>
    <p>Session ID: <%= session.getId() %></p>
    <p>Creation Time: <%= new java.util.Date(session.getCreationTime()) %></p>
    <p>Is New: <%= session.isNew() %></p>
    
    <h2>Application (ServletContext)</h2>
    <p>Server Info: <%= application.getServerInfo() %></p>
    <p>Context Path: <%= application.getContextPath() %></p>
    
    <h2>PageContext</h2>
    <p>Servlet Name: <%= pageContext.getServletContext().getServletContextName() %></p>
    
    <h2>Out</h2>
    <%
        out.println("<p>Este mensaje se escribió usando el objeto 'out'</p>");
    %>
    
    <h2>Config</h2>
    <p>Servlet Name: <%= config.getServletName() %></p>
    
    <h2>Page</h2>
    <p>Class: <%= this.getClass().getName() %></p>
</body>
</html>


