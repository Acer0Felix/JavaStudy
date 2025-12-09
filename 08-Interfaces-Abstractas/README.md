# Tema 8: Interfaces y Clases Abstractas

Este tema cubre interfaces y clases abstractas, dos mecanismos importantes para lograr abstracción en Java.

## Contenido del Tema

- Interfaces básicas
- Clases abstractas
- Múltiples interfaces
- Métodos default en interfaces
- Interfaces funcionales
- Abstract vs Interface
- Herencia de interfaces
- Clases y enums en interfaces
- Interfaces marcadoras
- Patrón Strategy con interfaces

## Ejemplos Incluidos

### Ejemplo 1: Interfaces Básicas
Muestra cómo definir e implementar interfaces usando `implements`.

**Compilación y ejecución:**
```bash
javac Ejemplo01_InterfacesBasicas.java
java Ejemplo01_InterfacesBasicas
```

### Ejemplo 2: Clases Abstractas
Explica clases abstractas que no se pueden instanciar directamente.

**Compilación y ejecución:**
```bash
javac Ejemplo02_ClasesAbstractas.java
java Ejemplo02_ClasesAbstractas
```

### Ejemplo 3: Múltiples Interfaces
Demuestra cómo una clase puede implementar varias interfaces.

**Compilación y ejecución:**
```bash
javac Ejemplo03_MultiplesInterfaces.java
java Ejemplo03_MultiplesInterfaces
```

### Ejemplo 4: Métodos Default en Interfaces
Muestra métodos con implementación por defecto (Java 8+).

**Compilación y ejecución:**
```bash
javac Ejemplo04_InterfacesDefault.java
java Ejemplo04_InterfacesDefault
```

### Ejemplo 5: Interfaces Funcionales
Explica interfaces con un solo método abstracto y uso con lambdas.

**Compilación y ejecución:**
```bash
javac Ejemplo05_InterfacesFuncionales.java
java Ejemplo05_InterfacesFuncionales
```

### Ejemplo 6: Abstract vs Interface
Compara clases abstractas e interfaces y cuándo usar cada una.

**Compilación y ejecución:**
```bash
javac Ejemplo06_AbstractVsInterface.java
java Ejemplo06_AbstractVsInterface
```

### Ejemplo 7: Herencia de Interfaces
Muestra cómo interfaces pueden extender otras interfaces.

**Compilación y ejecución:**
```bash
javac Ejemplo07_HerenciaInterfaces.java
java Ejemplo07_HerenciaInterfaces
```

### Ejemplo 8: Clases y Enums en Interfaces
Demuestra que interfaces pueden contener clases y enums anidados.

**Compilación y ejecución:**
```bash
javac Ejemplo08_ClasesAnidadasInterfaces.java
java Ejemplo08_ClasesAnidadasInterfaces
```

### Ejemplo 9: Interfaces Marcadoras
Explica interfaces sin métodos que solo marcan tipos.

**Compilación y ejecución:**
```bash
javac Ejemplo09_Marcadores.java
java Ejemplo09_Marcadores
```

### Ejemplo 10: Patrón Strategy
Muestra un uso práctico de interfaces implementando el patrón Strategy.

**Compilación y ejecución:**
```bash
javac Ejemplo10_PatronStrategy.java
java Ejemplo10_PatronStrategy
```

## Conceptos Clave

1. **Interface**: Contrato que define qué métodos debe implementar una clase
2. **Clase Abstracta**: Clase que no se puede instanciar, puede tener métodos abstractos y concretos
3. **implements**: Palabra clave para implementar interfaces
4. **Métodos Default**: Métodos con implementación en interfaces (Java 8+)
5. **Interface Funcional**: Interface con un solo método abstracto
6. **@FunctionalInterface**: Anotación para marcar interfaces funcionales
7. **Múltiple Implementación**: Una clase puede implementar varias interfaces
8. **Herencia de Interfaces**: Interfaces pueden extender otras interfaces

## Diferencias: Abstract vs Interface

| Característica | Clase Abstracta | Interface |
|---------------|-----------------|-----------|
| Instanciación | No | No |
| Métodos abstractos | Sí | Sí (antes de Java 8) |
| Métodos concretos | Sí | Sí (default desde Java 8) |
| Variables | Cualquier tipo | Solo constantes (public static final) |
| Herencia múltiple | No | Sí (implementar múltiples interfaces) |
| Constructores | Sí | No |
| Estado | Puede tener | No puede tener |

## Cuándo Usar Cada Una

- **Clase Abstracta**: Cuando hay código común que compartir entre clases relacionadas
- **Interface**: Cuando necesitas definir un contrato que pueden cumplir clases no relacionadas

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 9: Excepciones**.


