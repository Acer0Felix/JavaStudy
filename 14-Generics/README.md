# Tema 14: Generics

Este tema cubre la programación genérica en Java usando tipos genéricos para crear código reutilizable y type-safe.

## Contenido del Tema

- Generics básicos
- Métodos genéricos
- Wildcards
- Tipos acotados (Bounded Types)
- Interfaces genéricas
- Generics y herencia
- Type Erasure
- Múltiples tipos genéricos
- Métodos estáticos genéricos
- Generics avanzado

## Ejemplos Incluidos

### Ejemplo 1: Generics Básicos
Muestra cómo crear clases genéricas usando parámetros de tipo.

**Compilación y ejecución:**
```bash
javac Ejemplo01_GenericsBasicos.java
java Ejemplo01_GenericsBasicos
```

### Ejemplo 2: Métodos Genéricos
Explica cómo crear métodos que aceptan tipos genéricos.

**Compilación y ejecución:**
```bash
javac Ejemplo02_MetodosGenericos.java
java Ejemplo02_MetodosGenericos
```

### Ejemplo 3: Wildcards
Demuestra el uso de `? extends` y `? super` para flexibilidad.

**Compilación y ejecución:**
```bash
javac Ejemplo03_Wildcards.java
java Ejemplo03_Wildcards
```

### Ejemplo 4: Tipos Acotados
Muestra cómo limitar tipos genéricos usando `extends`.

**Compilación y ejecución:**
```bash
javac Ejemplo04_BoundedTypes.java
java Ejemplo04_BoundedTypes
```

### Ejemplo 5: Interfaces Genéricas
Explica cómo crear interfaces con tipos genéricos.

**Compilación y ejecución:**
```bash
javac Ejemplo05_InterfacesGenericas.java
java Ejemplo05_InterfacesGenericas
```

### Ejemplo 6: Generics y Herencia
Demuestra las relaciones entre tipos genéricos y herencia.

**Compilación y ejecución:**
```bash
javac Ejemplo06_GenericsHerencia.java
java Ejemplo06_GenericsHerencia
```

### Ejemplo 7: Type Erasure
Explica cómo Java elimina información de tipos en tiempo de ejecución.

**Compilación y ejecución:**
```bash
javac Ejemplo07_TypeErasure.java
java Ejemplo07_TypeErasure
```

### Ejemplo 8: Múltiples Tipos Genéricos
Muestra clases con varios parámetros de tipo.

**Compilación y ejecución:**
```bash
javac Ejemplo08_MultiplesTipos.java
java Ejemplo08_MultiplesTipos
```

### Ejemplo 9: Métodos Estáticos Genéricos
Explica métodos estáticos con tipos genéricos.

**Compilación y ejecución:**
```bash
javac Ejemplo09_GenericsMetodosEstaticos.java
java Ejemplo09_GenericsMetodosEstaticos
```

### Ejemplo 10: Generics Avanzado
Ejemplo completo combinando todos los conceptos.

**Compilación y ejecución:**
```bash
javac Ejemplo10_GenericsAvanzado.java
java Ejemplo10_GenericsAvanzado
```

## Conceptos Clave

1. **Generics**: Permiten crear clases, interfaces y métodos que trabajan con tipos
2. **Type Parameter**: Parámetro de tipo (T, E, K, V son convenciones comunes)
3. **Wildcard**: `?` representa un tipo desconocido
4. **extends**: Limita tipo a una clase o interfaz específica
5. **super**: Limita tipo a superclases
6. **Type Erasure**: Eliminación de información de tipos en tiempo de ejecución
7. **Raw Types**: Tipos sin parámetros genéricos (no recomendado)

## Ventajas de Generics

- **Type Safety**: Detecta errores en tiempo de compilación
- **Reutilización**: Código reutilizable para diferentes tipos
- **Sin casting**: No necesitas hacer casting explícito
- **Mejor rendimiento**: Evita boxing/unboxing innecesario

## Convenciones de Nombres

- **T**: Type (tipo general)
- **E**: Element (elemento de colección)
- **K**: Key (clave)
- **V**: Value (valor)
- **N**: Number (número)

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 15: Patrones de Diseño**.


