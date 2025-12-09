# Tema 5: Métodos y Funciones

Este tema cubre cómo crear y usar métodos (funciones) en Java para organizar y reutilizar código.

## Contenido del Tema

- Métodos básicos
- Parámetros de métodos
- Valores de retorno
- Sobrecarga de métodos
- Recursión
- Alcance de variables
- Parámetros por referencia
- Métodos estáticos
- Argumentos variables (VarArgs)
- Métodos de utilidad

## Ejemplos Incluidos

### Ejemplo 1: Métodos Básicos
Muestra cómo declarar y llamar métodos simples con y sin parámetros.

**Compilación y ejecución:**
```bash
javac Ejemplo01_MetodosBasicos.java
java Ejemplo01_MetodosBasicos
```

### Ejemplo 2: Parámetros de Métodos
Explica cómo pasar diferentes tipos de parámetros a los métodos.

**Compilación y ejecución:**
```bash
javac Ejemplo02_Parametros.java
java Ejemplo02_Parametros
```

### Ejemplo 3: Valores de Retorno
Demuestra métodos que devuelven diferentes tipos de valores (int, double, String, boolean, arrays).

**Compilación y ejecución:**
```bash
javac Ejemplo03_ValorRetorno.java
java Ejemplo03_ValorRetorno
```

### Ejemplo 4: Sobrecarga de Métodos
Muestra cómo crear múltiples métodos con el mismo nombre pero diferentes parámetros.

**Compilación y ejecución:**
```bash
javac Ejemplo04_SobrecargaMetodos.java
java Ejemplo04_SobrecargaMetodos
```

### Ejemplo 5: Recursión
Explica métodos recursivos que se llaman a sí mismos, con ejemplos de factorial y Fibonacci.

**Compilación y ejecución:**
```bash
javac Ejemplo05_Recursion.java
java Ejemplo05_Recursion
```

### Ejemplo 6: Alcance de Variables
Muestra el alcance (scope) de variables en métodos: locales, parámetros y de clase.

**Compilación y ejecución:**
```bash
javac Ejemplo06_AlcanceVariables.java
java Ejemplo06_AlcanceVariables
```

### Ejemplo 7: Parámetros por Referencia
Explica cómo se pasan objetos y arrays por referencia vs primitivos por valor.

**Compilación y ejecución:**
```bash
javac Ejemplo07_ParametrosReferencia.java
java Ejemplo07_ParametrosReferencia
```

### Ejemplo 8: Métodos Estáticos
Demuestra métodos estáticos que pertenecen a la clase, no a instancias.

**Compilación y ejecución:**
```bash
javac Ejemplo08_MetodosEstaticos.java
java Ejemplo08_MetodosEstaticos
```

### Ejemplo 9: Argumentos Variables (VarArgs)
Muestra cómo crear métodos que aceptan un número variable de argumentos.

**Compilación y ejecución:**
```bash
javac Ejemplo09_VarArgs.java
java Ejemplo09_VarArgs
```

### Ejemplo 10: Métodos de Utilidad
Ejemplos de métodos comunes y reutilizables para tareas frecuentes.

**Compilación y ejecución:**
```bash
javac Ejemplo10_MetodosUtilidad.java
java Ejemplo10_MetodosUtilidad
```

## Conceptos Clave

1. **Método**: Bloque de código que realiza una tarea específica
2. **Parámetros**: Valores que se pasan al método
3. **Retorno**: Valor que el método devuelve (puede ser void)
4. **Sobrecarga**: Múltiples métodos con el mismo nombre pero diferentes parámetros
5. **Recursión**: Método que se llama a sí mismo
6. **Alcance**: Visibilidad de variables en diferentes partes del código
7. **Estático**: Método que pertenece a la clase, no a instancias
8. **VarArgs**: Argumentos variables usando `...`

## Sintaxis Básica

```java
// Método sin retorno
static void nombreMetodo() {
    // código
}

// Método con parámetros y retorno
static tipoRetorno nombreMetodo(tipoParam1 param1, tipoParam2 param2) {
    // código
    return valor;
}

// VarArgs
static void metodo(int... numeros) {
    // código
}
```

## Buenas Prácticas

1. Usar nombres descriptivos para métodos
2. Mantener métodos pequeños y enfocados
3. Un método debe hacer una sola cosa
4. Documentar métodos complejos
5. Evitar métodos demasiado largos
6. Usar sobrecarga cuando tenga sentido

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 6: Clases y Objetos**.


