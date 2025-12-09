# Tema 17: JSP (JavaServer Pages)

Este tema cubre JSP, una tecnología que permite crear páginas web dinámicas usando Java.

## Contenido del Tema

- JSP básico
- Directivas JSP
- Scriptlets
- Expresiones
- Objetos implícitos
- Action Tags
- Expression Language (EL)
- Custom Tags
- JSP con Servlet
- JSP avanzado

## Requisitos Previos

- Conocimiento de Java Servlet
- HTML básico
- Servidor de aplicaciones (Tomcat)

## Estructura de Archivos JSP

Los archivos JSP tienen extensión `.jsp` y se ubican en el directorio `web/` del proyecto.

## Ejemplos Incluidos

### Ejemplo 1: JSP Básico
Página JSP simple que muestra información básica.

**Características:**
- Directiva `<%@ page %>`
- Expresiones `<%= %>`
- Mezcla de HTML y Java

**Acceso:** `http://localhost:8080/app/Ejemplo01_JSPBasico.jsp`

### Ejemplo 2: Directivas JSP
Muestra las diferentes directivas disponibles.

**Directivas principales:**
- `<%@ page %>`: Configuración de la página
- `<%@ include %>`: Incluir otros archivos
- `<%@ taglib %>`: Importar librerías de tags

### Ejemplo 3: Scriptlets
Código Java embebido en JSP usando `<% %>`.

**Uso:**
```jsp
<%
    // Código Java aquí
    String variable = "valor";
%>
```

### Ejemplo 4: Expresiones
Declaraciones y expresiones en JSP.

**Sintaxis:**
- Declaraciones: `<%! %>`
- Expresiones: `<%= %>`

### Ejemplo 5: Objetos Implícitos
Objetos disponibles automáticamente en JSP.

**Objetos:**
- `request`: HttpServletRequest
- `response`: HttpServletResponse
- `session`: HttpSession
- `application`: ServletContext
- `out`: JspWriter
- `pageContext`: PageContext
- `config`: ServletConfig
- `page`: Object (this)

### Ejemplo 6: Action Tags
Tags estándar de JSP.

**Tags principales:**
- `<jsp:include>`: Incluir recursos
- `<jsp:forward>`: Redirigir
- `<jsp:useBean>`: Usar JavaBeans
- `<jsp:setProperty>`: Establecer propiedades
- `<jsp:getProperty>`: Obtener propiedades
- `<jsp:param>`: Pasar parámetros

### Ejemplo 7: Expression Language (EL)
Sintaxis simplificada para acceder a datos.

**Sintaxis:** `${expresion}`

**Ejemplos:**
- `${nombre}`: Atributo de request
- `${sessionScope.usuario}`: Atributo de sesión
- `${datos.ciudad}`: Propiedad de objeto
- `${edad > 18}`: Expresión booleana

### Ejemplo 8: Custom Tags
Crear y usar tags personalizados.

**Pasos:**
1. Crear clase Tag Handler
2. Definir en TLD (Tag Library Descriptor)
3. Usar en JSP con `<%@ taglib %>`

### Ejemplo 9: JSP con Servlet
Combinar JSP y Servlet para separar lógica y presentación.

**Patrón:**
- Servlet: Lógica de negocio
- JSP: Presentación

### Ejemplo 10: JSP Avanzado
Ejemplo completo combinando todas las características.

## Conceptos Clave

1. **JSP**: JavaServer Pages - tecnología para crear páginas web dinámicas
2. **Directiva**: Instrucciones para el contenedor JSP
3. **Scriptlet**: Bloque de código Java
4. **Expression**: Expresión que se evalúa y muestra
5. **EL**: Expression Language - sintaxis simplificada
6. **Action Tags**: Tags estándar de JSP
7. **Custom Tags**: Tags personalizados
8. **Objetos Implícitos**: Objetos disponibles automáticamente

## Ciclo de Vida de JSP

1. **Traducción**: JSP se convierte en servlet
2. **Compilación**: Servlet se compila
3. **Carga**: Servlet se carga en memoria
4. **Inicialización**: Se llama `jspInit()`
5. **Servicio**: Se llama `_jspService()` para cada request
6. **Destrucción**: Se llama `jspDestroy()`

## Buenas Prácticas

1. **Evitar Scriptlets**: Usar EL y JSTL en su lugar
2. **Separar lógica y presentación**: Usar servlets para lógica
3. **Usar EL**: Más limpio que scriptlets
4. **Reutilizar código**: Usar includes y custom tags
5. **Validar entrada**: Siempre validar datos del usuario
6. **Manejar errores**: Usar `errorPage` y `isErrorPage`

## Directivas Comunes

```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page errorPage="error.jsp" %>
<%@ include file="header.jsp" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
```

## Expression Language (EL)

**Operadores:**
- Aritméticos: `+`, `-`, `*`, `/`, `%`
- Relacionales: `==`, `!=`, `<`, `>`, `<=`, `>=`
- Lógicos: `&&`, `||`, `!`
- Empty: `empty`
- Ternario: `? :`

**Scopes:**
- `pageScope`
- `requestScope`
- `sessionScope`
- `applicationScope`

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 18: JSTL (JSP Standard Tag Library)**.


