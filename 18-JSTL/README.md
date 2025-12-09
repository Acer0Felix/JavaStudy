# Tema 18: JSTL (JSP Standard Tag Library)

Este tema cubre JSTL, una librería de tags estándar que simplifica el desarrollo JSP.

## Contenido del Tema

- JSTL Core básico
- Condicionales
- Iteración
- Tags de URL
- Formatting (fmt)
- SQL (no recomendado)
- Functions
- XML
- JSTL completo
- JSTL avanzado

## Requisitos Previos

- Conocimiento de JSP
- Servidor de aplicaciones (Tomcat)
- Librerías JSTL en el classpath

## Dependencias

Necesitas agregar las siguientes librerías JSTL a `WEB-INF/lib/`:
- `jstl-1.2.jar`
- `standard-1.1.2.jar` (o versión equivalente)

## Librerías JSTL

1. **Core (c)**: Tags básicos (set, if, forEach, etc.)
2. **Formatting (fmt)**: Formateo de números y fechas
3. **SQL (sql)**: Acceso a base de datos (no recomendado)
4. **XML (x)**: Procesamiento de XML
5. **Functions (fn)**: Funciones de utilidad

## Ejemplos Incluidos

### Ejemplo 1: JSTL Core Básico
Tags básicos: `c:set`, `c:out`, `c:remove`, `c:catch`.

**Tags principales:**
- `<c:set>`: Establecer variable
- `<c:out>`: Mostrar valor
- `<c:remove>`: Eliminar variable
- `<c:catch>`: Manejar excepciones

### Ejemplo 2: Condicionales
Tags para control de flujo: `c:if`, `c:choose`, `c:when`, `c:otherwise`.

**Sintaxis:**
```jsp
<c:if test="${condicion}">
    <!-- contenido -->
</c:if>

<c:choose>
    <c:when test="${condicion1}">...</c:when>
    <c:when test="${condicion2}">...</c:when>
    <c:otherwise>...</c:otherwise>
</c:choose>
```

### Ejemplo 3: Iteración
Tags para iterar: `c:forEach`, `c:forTokens`.

**Características:**
- Iterar sobre colecciones
- Obtener índice con `varStatus`
- Iterar sobre Maps
- Dividir strings con tokens

### Ejemplo 4: Tags de URL
Tags para manejar URLs: `c:url`, `c:import`, `c:redirect`, `c:param`.

**Uso:**
- Construir URLs con parámetros
- Importar recursos
- Redirigir a otras páginas

### Ejemplo 5: Formatting (fmt)
Formateo de números y fechas.

**Tags principales:**
- `<fmt:formatNumber>`: Formatear números
- `<fmt:formatDate>`: Formatear fechas
- `<fmt:parseNumber>`: Parsear números
- `<fmt:parseDate>`: Parsear fechas
- `<fmt:setLocale>`: Configurar locale

### Ejemplo 6: SQL
Tags para acceso a base de datos (NO recomendado en producción).

**Nota:** Usar JDBC o JPA en su lugar para aplicaciones reales.

### Ejemplo 7: Functions
Funciones de utilidad para strings y colecciones.

**Funciones comunes:**
- `fn:length()`: Longitud
- `fn:toUpperCase()`: Mayúsculas
- `fn:toLowerCase()`: Minúsculas
- `fn:trim()`: Eliminar espacios
- `fn:contains()`: Contiene
- `fn:split()`: Dividir string
- `fn:join()`: Unir array
- `fn:escapeXml()`: Escapar XML

### Ejemplo 8: XML
Tags para procesar XML y XSLT.

**Tags:**
- `<x:parse>`: Parsear XML
- `<x:out>`: Mostrar valor
- `<x:forEach>`: Iterar sobre XML
- `<x:if>`: Condicional
- `<x:transform>`: Transformar con XSLT

### Ejemplo 9: JSTL Completo
Ejemplo combinando múltiples librerías.

### Ejemplo 10: JSTL Avanzado
Ejemplo avanzado con paginación y filtros.

## Conceptos Clave

1. **JSTL**: Librería estándar de tags para JSP
2. **Core**: Tags básicos y esenciales
3. **Formatting**: Formateo de datos
4. **Functions**: Funciones de utilidad
5. **EL**: Expression Language usado con JSTL
6. **Scopes**: page, request, session, application

## Ventajas de JSTL

- **Código más limpio**: Evita scriptlets
- **Reutilizable**: Tags estándar
- **Mantenible**: Separación de lógica y presentación
- **Type-safe**: Menos errores
- **Internacionalización**: Soporte para i18n

## Comparación: Scriptlets vs JSTL

**Scriptlets (No recomendado):**
```jsp
<%
    for (String item : items) {
        out.println(item);
    }
%>
```

**JSTL (Recomendado):**
```jsp
<c:forEach var="item" items="${items}">
    ${item}
</c:forEach>
```

## Buenas Prácticas

1. **Usar JSTL en lugar de scriptlets**
2. **Usar EL para acceder a datos**
3. **Evitar JSTL SQL en producción**
4. **Usar formatting para números y fechas**
5. **Aprovechar functions para manipulación de strings**
6. **Separar lógica de presentación**

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 19: JSF (JavaServer Faces)**.


