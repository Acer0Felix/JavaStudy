# Tema 24: Spring Frontend

Este tema cubre el desarrollo de aplicaciones web frontend usando Spring MVC y Spring Boot.

## Contenido del Tema

- Controller básico
- RequestMapping
- Parámetros de request
- PathVariable
- Model y ModelAndView
- Formularios
- Thymeleaf básico
- REST Controller
- Validación
- Spring Boot completo
- Thymeleaf avanzado
- Interceptors
- Manejo de excepciones
- AJAX
- Spring Boot avanzado

## Requisitos Previos

- Conocimiento de Java
- Conocimiento básico de HTML
- Maven o Gradle
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Configuración del Proyecto

### Estructura del Proyecto

```
proyecto/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/ejemplo/
│       │       └── controller/
│       ├── resources/
│       │   ├── templates/    # Plantillas Thymeleaf
│       │   ├── static/       # Archivos estáticos (CSS, JS)
│       │   └── application.properties
│       └── webapp/
└── pom.xml
```

### Dependencias Maven

Ver `pom.xml` para las dependencias completas. Principales:
- `spring-boot-starter-web`
- `spring-boot-starter-thymeleaf`
- `spring-boot-starter-validation`

## Ejemplos Incluidos

### Ejemplo 1: Controller Básico
Controlador Spring MVC simple que responde con texto.

**Características:**
- `@Controller`: Marca la clase como controlador
- `@GetMapping`: Mapea peticiones GET
- `@ResponseBody`: Retorna el cuerpo directamente

### Ejemplo 2: RequestMapping
Mapeo avanzado de URLs y métodos HTTP.

**Anotaciones:**
- `@RequestMapping`: Mapeo flexible
- `method = RequestMethod.GET/POST/PUT/DELETE`
- Múltiples rutas

### Ejemplo 3: Parámetros de Request
Obtener parámetros de la petición HTTP.

**Anotaciones:**
- `@RequestParam`: Obtener parámetros
- `required = false`: Parámetro opcional
- `defaultValue`: Valor por defecto

### Ejemplo 4: PathVariable
Variables en la ruta URL.

**Uso:**
```java
@GetMapping("/usuario/{id}")
public String usuario(@PathVariable Long id) { }
```

### Ejemplo 5: Model y ModelAndView
Pasar datos a la vista.

**Opciones:**
- `Model`: Agregar atributos
- `ModelAndView`: Vista y atributos juntos

### Ejemplo 6: Formularios
Procesar formularios HTML.

**Flujo:**
1. GET: Mostrar formulario
2. POST: Procesar datos
3. `@ModelAttribute`: Binding automático

### Ejemplo 7: Thymeleaf Básico
Plantillas Thymeleaf para vistas.

**Características:**
- `th:text`: Mostrar texto
- `th:if`: Condicionales
- `th:each`: Iteración
- `th:href`: Enlaces
- `th:field`: Campos de formulario

### Ejemplo 8: REST Controller
API REST con Spring.

**Características:**
- `@RestController`: Controller REST
- `@RequestBody`: Recibir JSON
- `ResponseEntity`: Respuestas HTTP personalizadas

### Ejemplo 9: Validación
Validar datos de entrada.

**Anotaciones:**
- `@Valid`: Activar validación
- `@NotBlank`, `@Email`, `@Min`, `@Size`
- `BindingResult`: Resultados de validación

### Ejemplo 10: Spring Boot Completo
Aplicación completa con CRUD.

**Características:**
- CRUD completo
- Thymeleaf
- Model binding
- Redirecciones

### Ejemplo 11: Thymeleaf Avanzado
Características avanzadas de Thymeleaf.

**Características:**
- Fragmentos
- Expresiones complejas
- Formateo de números y fechas
- Iteración con estado

### Ejemplo 12: Interceptors
Interceptar requests y responses.

**Uso:**
- Logging
- Autenticación
- Agregar atributos comunes
- Medir tiempo de ejecución

### Ejemplo 13: Manejo de Excepciones
Manejar excepciones globalmente.

**Anotaciones:**
- `@ControllerAdvice`: Manejo global
- `@ExceptionHandler`: Manejar excepciones específicas

### Ejemplo 14: AJAX
Respuestas JSON para AJAX.

**Características:**
- Endpoints que retornan JSON
- `ResponseEntity` para control de estado
- Autocompletado

### Ejemplo 15: Spring Boot Avanzado
Aplicación completa con todas las características.

**Incluye:**
- CORS configurado
- API REST completa
- Manejo de errores
- Validación

## Conceptos Clave

1. **@Controller**: Marca clase como controlador MVC
2. **@RestController**: Controller para APIs REST
3. **@RequestMapping**: Mapeo de URLs
4. **@GetMapping/@PostMapping**: Mapeo específico por método
5. **@RequestParam**: Parámetros de query
6. **@PathVariable**: Variables en la ruta
7. **@ModelAttribute**: Binding de objetos
8. **@Valid**: Validación de datos
9. **Thymeleaf**: Motor de plantillas
10. **Model**: Pasar datos a la vista

## Anotaciones Principales

### Controllers
- `@Controller`: Controller MVC
- `@RestController`: Controller REST
- `@RequestMapping`: Mapeo base
- `@GetMapping`, `@PostMapping`, etc.: Mapeo por método

### Parámetros
- `@RequestParam`: Parámetro de query
- `@PathVariable`: Variable en ruta
- `@RequestBody`: Cuerpo de petición (JSON)
- `@ModelAttribute`: Objeto del modelo

### Respuestas
- `@ResponseBody`: Retornar cuerpo directamente
- `ResponseEntity`: Control completo de respuesta

## Thymeleaf - Sintaxis Básica

```html
<!-- Mostrar variable -->
<p th:text="${mensaje}">Texto por defecto</p>

<!-- Condicional -->
<div th:if="${condicion}">Contenido</div>

<!-- Iteración -->
<li th:each="item : ${items}" th:text="${item}">Item</li>

<!-- Enlaces -->
<a th:href="@{/ruta/{id}(id=${id})}">Enlace</a>

<!-- Formularios -->
<input th:field="*{nombre}" />
```

## Buenas Prácticas

1. **Separar controladores**: Uno para web, otro para REST
2. **Usar DTOs**: Objetos de transferencia de datos
3. **Validar entrada**: Siempre validar datos del usuario
4. **Manejar excepciones**: Usar `@ControllerAdvice`
5. **Usar Thymeleaf**: Evitar JSP cuando sea posible
6. **RESTful**: Seguir convenciones REST
7. **Código limpio**: Mantener controladores simples

## Configuración

### application.properties
```properties
server.port=8080
spring.thymeleaf.cache=false
spring.messages.basename=messages
```

### CORS
```java
@Bean
public WebMvcConfigurer corsConfigurer() {
    return new WebMvcConfigurer() {
        @Override
        public void addCorsMappings(CorsRegistry registry) {
            registry.addMapping("/api/**")
                    .allowedOrigins("http://localhost:3000");
        }
    };
}
```

## Ejecución

```bash
# Compilar y ejecutar
mvn spring-boot:run

# O ejecutar la clase principal
java -jar target/spring-frontend-1.0.0.jar
```

## Recursos Adicionales

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring MVC Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html)
- [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)

## Siguiente Tema

Has completado el curso completo de Java, incluyendo Java Enterprise y Spring Frontend. ¡Felicidades!


