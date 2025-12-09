# Tema 13: Anotaciones y Reflexión

Este tema cubre anotaciones (metadatos) y reflexión (inspección de código en tiempo de ejecución).

## Contenido del Tema

- Anotaciones básicas
- Anotaciones estándar
- Reflexión básica
- Invocar métodos
- Modificar campos
- Crear instancias
- Procesar anotaciones
- Anotaciones en parámetros
- Reflexión avanzada
- Proxy dinámico

## Ejemplos Incluidos

### Ejemplo 1: Anotaciones Básicas
Muestra cómo crear y usar anotaciones personalizadas.

**Compilación y ejecución:**
```bash
javac Ejemplo01_AnotacionesBasicas.java
java Ejemplo01_AnotacionesBasicas
```

### Ejemplo 2: Anotaciones Estándar
Explica anotaciones predefinidas como @Override, @Deprecated, @SuppressWarnings.

**Compilación y ejecución:**
```bash
javac Ejemplo02_AnotacionesEstándar.java
java Ejemplo02_AnotacionesEstándar
```

### Ejemplo 3: Reflexión Básica
Demuestra cómo obtener información de clases en tiempo de ejecución.

**Compilación y ejecución:**
```bash
javac Ejemplo03_ReflexionBasica.java
java Ejemplo03_ReflexionBasica
```

### Ejemplo 4: Invocar Métodos
Muestra cómo llamar métodos dinámicamente usando reflexión.

**Compilación y ejecución:**
```bash
javac Ejemplo04_InvocarMetodos.java
java Ejemplo04_InvocarMetodos
```

### Ejemplo 5: Modificar Campos
Explica cómo acceder y modificar campos privados.

**Compilación y ejecución:**
```bash
javac Ejemplo05_ModificarCampos.java
java Ejemplo05_ModificarCampos
```

### Ejemplo 6: Crear Instancias
Demuestra cómo instanciar objetos dinámicamente.

**Compilación y ejecución:**
```bash
javac Ejemplo06_CrearInstancias.java
java Ejemplo06_CrearInstancias
```

### Ejemplo 7: Procesar Anotaciones
Muestra cómo leer anotaciones en tiempo de ejecución.

**Compilación y ejecución:**
```bash
javac Ejemplo07_ProcesarAnotaciones.java
java Ejemplo07_ProcesarAnotaciones
```

### Ejemplo 8: Anotaciones en Parámetros
Explica cómo anotar parámetros de métodos.

**Compilación y ejecución:**
```bash
javac Ejemplo08_AnotacionesParametros.java
java Ejemplo08_AnotacionesParametros
```

### Ejemplo 9: Reflexión Avanzada
Demuestra obtención de información detallada de clases.

**Compilación y ejecución:**
```bash
javac Ejemplo09_ReflexionAvanzada.java
java Ejemplo09_ReflexionAvanzada
```

### Ejemplo 10: Proxy Dinámico
Muestra cómo crear proxies dinámicos con reflexión.

**Compilación y ejecución:**
```bash
javac Ejemplo10_Proxy.java
java Ejemplo10_Proxy
```

## Conceptos Clave

1. **Anotación**: Metadatos que se pueden adjuntar a código
2. **@Retention**: Define cuándo está disponible la anotación
3. **@Target**: Define dónde se puede usar la anotación
4. **Reflexión**: Capacidad de inspeccionar código en tiempo de ejecución
5. **Class**: Representa una clase en tiempo de ejecución
6. **Method**: Representa un método
7. **Field**: Representa un campo
8. **Constructor**: Representa un constructor
9. **Proxy**: Objeto que actúa como intermediario
10. **InvocationHandler**: Maneja invocaciones de métodos en proxies

## Anotaciones Estándar

- **@Override**: Indica sobrescritura de método
- **@Deprecated**: Marca código como obsoleto
- **@SuppressWarnings**: Suprime advertencias del compilador
- **@SafeVarargs**: Indica que varargs es seguro
- **@FunctionalInterface**: Marca interfaz funcional

## Usos Comunes

- Frameworks (Spring, Hibernate) usan anotaciones para configuración
- Reflexión se usa en serialización, frameworks, herramientas
- Proxies se usan en AOP (Aspect-Oriented Programming)

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 14: Generics**.


