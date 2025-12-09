# Tema 16: Java Servlet

Este tema cubre el desarrollo de aplicaciones web usando Java Servlets, la base de la programación web en Java.

## Contenido del Tema

- Servlet básico
- Métodos GET y POST
- Parámetros de request
- Manejo de sesiones
- Cookies
- Filtros
- RequestDispatcher
- ServletContext
- Listeners
- Servlet avanzado

## Requisitos Previos

- Java JDK 8 o superior
- Servidor de aplicaciones (Tomcat, Jetty, etc.)
- Conocimiento básico de HTTP y HTML

## Configuración del Proyecto

### Estructura de Directorios

```
proyecto/
├── src/
│   └── Ejemplo01_ServletBasico.java
├── web/
│   ├── WEB-INF/
│   │   └── web.xml
│   └── index.html
└── lib/
```

### Dependencias

Necesitas las siguientes librerías en `WEB-INF/lib/`:
- `servlet-api.jar` (incluida en Tomcat)

## Ejemplos Incluidos

### Ejemplo 1: Servlet Básico
Muestra cómo crear un servlet simple que responde con HTML.

**Compilación:**
```bash
javac -cp $CATALINA_HOME/lib/servlet-api.jar Ejemplo01_ServletBasico.java
```

**Despliegue:**
1. Copia el `.class` a `WEB-INF/classes/`
2. Configura en `web.xml` o usa anotaciones `@WebServlet`
3. Inicia el servidor Tomcat
4. Accede a: `http://localhost:8080/tu-app/basico`

### Ejemplo 2: Métodos GET y POST
Explica cómo manejar diferentes tipos de peticiones HTTP.

**Características:**
- `doGet()`: Para peticiones GET
- `doPost()`: Para peticiones POST
- Ambos métodos pueden ser sobrescritos

### Ejemplo 3: Parámetros de Request
Demuestra cómo obtener parámetros de la petición HTTP.

**Métodos importantes:**
- `request.getParameter(String name)`: Obtener un parámetro
- `request.getParameterValues(String name)`: Obtener múltiples valores
- `request.getParameterMap()`: Obtener todos los parámetros

### Ejemplo 4: Manejo de Sesiones
Muestra cómo usar `HttpSession` para mantener estado entre peticiones.

**Conceptos clave:**
- `request.getSession()`: Obtener o crear sesión
- `session.setAttribute()`: Guardar datos en sesión
- `session.getAttribute()`: Recuperar datos de sesión
- `session.invalidate()`: Invalidar sesión

### Ejemplo 5: Cookies
Explica cómo usar cookies para almacenar información en el cliente.

**Operaciones:**
- Crear: `new Cookie(name, value)`
- Enviar: `response.addCookie(cookie)`
- Leer: `request.getCookies()`
- Configurar: `setMaxAge()`, `setPath()`, `setDomain()`

### Ejemplo 6: Filtros
Demuestra cómo interceptar requests y responses usando filtros.

**Implementación:**
- Implementar interfaz `Filter`
- Anotar con `@WebFilter` o configurar en `web.xml`
- Métodos: `init()`, `doFilter()`, `destroy()`

### Ejemplo 7: RequestDispatcher
Muestra cómo redirigir o incluir otros recursos.

**Métodos:**
- `forward()`: Transfiere control a otro recurso
- `include()`: Incluye contenido de otro recurso
- `sendRedirect()`: Redirección HTTP

### Ejemplo 8: ServletContext
Explica cómo compartir datos a nivel de aplicación.

**Uso:**
- `getServletContext()`: Obtener contexto
- `setAttribute()` / `getAttribute()`: Compartir datos
- `getInitParameter()`: Obtener parámetros de inicialización

### Ejemplo 9: Servlet Listeners
Muestra cómo escuchar eventos del ciclo de vida de la aplicación.

**Tipos de listeners:**
- `ServletContextListener`: Eventos de contexto
- `HttpSessionListener`: Eventos de sesión
- `ServletRequestListener`: Eventos de request

### Ejemplo 10: Servlet Avanzado
Ejemplo completo combinando múltiples características.

**Características incluidas:**
- Anotaciones `@WebServlet`
- Manejo de sesiones
- Procesamiento de parámetros
- Información de request

## Conceptos Clave

1. **Servlet**: Clase Java que extiende `HttpServlet` y maneja peticiones HTTP
2. **Request**: Objeto `HttpServletRequest` con información de la petición
3. **Response**: Objeto `HttpServletResponse` para enviar respuesta
4. **Session**: `HttpSession` para mantener estado entre peticiones
5. **Context**: `ServletContext` para datos a nivel de aplicación
6. **Filter**: Intercepta requests/responses antes de llegar al servlet
7. **Listener**: Escucha eventos del ciclo de vida

## Ciclo de Vida del Servlet

1. **Carga**: El servidor carga la clase del servlet
2. **Inicialización**: Se llama `init()` una vez
3. **Servicio**: Se llama `doGet()` o `doPost()` para cada request
4. **Destrucción**: Se llama `destroy()` cuando se detiene la aplicación

## Buenas Prácticas

1. Usar anotaciones `@WebServlet` en lugar de `web.xml` cuando sea posible
2. Cerrar recursos (PrintWriter, etc.) apropiadamente
3. Validar y sanitizar parámetros de entrada
4. Usar sesiones para datos temporales, contexto para datos compartidos
5. Implementar filtros para logging, autenticación, etc.
6. Manejar excepciones apropiadamente

## Configuración en web.xml

```xml
<servlet>
    <servlet-name>MiServlet</servlet-name>
    <servlet-class>com.ejemplo.MiServlet</servlet-class>
</servlet>
<servlet-mapping>
    <servlet-name>MiServlet</servlet-name>
    <url-pattern>/mi-servlet</url-pattern>
</servlet-mapping>
```

## Anotaciones (Java EE 6+)

```java
@WebServlet(name = "MiServlet", urlPatterns = {"/mi-servlet"})
public class MiServlet extends HttpServlet {
    // ...
}
```

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 17: JSP (JavaServer Pages)**.


