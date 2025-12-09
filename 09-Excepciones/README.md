# Tema 9: Excepciones

Este tema cubre el manejo de excepciones en Java para gestionar errores de manera controlada.

## Contenido del Tema

- Excepciones básicas
- try-catch-finally
- Múltiples bloques catch
- throws
- Excepciones personalizadas
- try-with-resources
- Checked vs Unchecked
- Stack Trace
- return en finally
- Buenas prácticas

## Ejemplos Incluidos

### Ejemplo 1: Excepciones Básicas
Muestra cómo usar try-catch para capturar y manejar excepciones.

**Compilación y ejecución:**
```bash
javac Ejemplo01_ExcepcionesBasicas.java
java Ejemplo01_ExcepcionesBasicas
```

### Ejemplo 2: try-catch-finally
Explica el bloque finally que siempre se ejecuta.

**Compilación y ejecución:**
```bash
javac Ejemplo02_TryCatchFinally.java
java Ejemplo02_TryCatchFinally
```

### Ejemplo 3: Múltiples bloques catch
Demuestra cómo capturar diferentes tipos de excepciones.

**Compilación y ejecución:**
```bash
javac Ejemplo03_MultiplesCatch.java
java Ejemplo03_MultiplesCatch
```

### Ejemplo 4: throws
Muestra cómo declarar excepciones que un método puede lanzar.

**Compilación y ejecución:**
```bash
javac Ejemplo04_Throws.java
java Ejemplo04_Throws
```

### Ejemplo 5: Excepciones Personalizadas
Explica cómo crear tus propias excepciones.

**Compilación y ejecución:**
```bash
javac Ejemplo05_ExcepcionesPersonalizadas.java
java Ejemplo05_ExcepcionesPersonalizadas
```

### Ejemplo 6: try-with-resources
Muestra el manejo automático de recursos (Java 7+).

**Compilación y ejecución:**
```bash
javac Ejemplo06_TryWithResources.java
java Ejemplo06_TryWithResources
```

### Ejemplo 7: Checked vs Unchecked
Explica la diferencia entre excepciones verificadas y no verificadas.

**Compilación y ejecución:**
```bash
javac Ejemplo07_CheckedVsUnchecked.java
java Ejemplo07_CheckedVsUnchecked
```

### Ejemplo 8: Stack Trace
Demuestra cómo obtener información sobre dónde ocurrió la excepción.

**Compilación y ejecución:**
```bash
javac Ejemplo08_StackTrace.java
java Ejemplo08_StackTrace
```

### Ejemplo 9: return en finally
Muestra el comportamiento de return en bloques finally.

**Compilación y ejecución:**
```bash
javac Ejemplo09_FinallyReturn.java
java Ejemplo09_FinallyReturn
```

### Ejemplo 10: Buenas Prácticas
Ejemplos de cómo manejar excepciones correctamente.

**Compilación y ejecución:**
```bash
javac Ejemplo10_ManejoExcepciones.java
java Ejemplo10_ManejoExcepciones
```

## Conceptos Clave

1. **Excepción**: Evento que interrumpe el flujo normal de ejecución
2. **try**: Bloque donde puede ocurrir una excepción
3. **catch**: Bloque que captura y maneja excepciones
4. **finally**: Bloque que siempre se ejecuta
5. **throw**: Lanzar una excepción manualmente
6. **throws**: Declarar excepciones que un método puede lanzar
7. **Checked Exception**: Debe ser manejada o declarada
8. **Unchecked Exception**: No necesita ser declarada (RuntimeException)
9. **try-with-resources**: Manejo automático de recursos
10. **Stack Trace**: Información sobre la pila de llamadas

## Jerarquía de Excepciones

```
Throwable
├── Error (no se deben capturar)
└── Exception
    ├── RuntimeException (Unchecked)
    │   ├── NullPointerException
    │   ├── ArrayIndexOutOfBoundsException
    │   └── ArithmeticException
    └── Checked Exceptions
        ├── IOException
        ├── FileNotFoundException
        └── SQLException
```

## Buenas Prácticas

1. Captura excepciones específicas, no Exception genérica
2. No ignores excepciones vacías
3. Usa try-with-resources para recursos
4. Lanza excepciones descriptivas
5. Documenta excepciones con @throws
6. No uses excepciones para control de flujo
7. Limpia recursos en finally o try-with-resources

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 10: Archivos y I/O**.


