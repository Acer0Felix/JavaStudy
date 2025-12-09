<%-- Ejemplo 4: Expresiones JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Expresiones</title>
</head>
<body>
    <h1>Expresiones JSP</h1>
    
    <%-- Declaraciones --%>
    <%!
        private int contador = 0;
        
        public int incrementar() {
            return ++contador;
        }
        
        public int sumar(int a, int b) {
            return a + b;
        }
    %>
    
    <p>Contador: <%= incrementar() %></p>
    <p>Suma de 5 + 3: <%= sumar(5, 3) %></p>
    <p>Fecha actual: <%= new java.util.Date() %></p>
    <p>Número aleatorio: <%= Math.random() %></p>
    <p>Raíz cuadrada de 16: <%= Math.sqrt(16) %></p>
</body>
</html>


