# Tema 7: Herencia y Polimorfismo

Este tema cubre la herencia (reutilización de código) y el polimorfismo (múltiples formas) en Java.

## Contenido del Tema

- Herencia básica
- Palabra clave 'super'
- Sobrescritura de métodos (Override)
- Polimorfismo
- Operador instanceof
- Jerarquía de herencia
- Palabra clave 'final'
- Clase Object
- Composición vs Herencia
- Polimorfismo avanzado

## Ejemplos Incluidos

### Ejemplo 1: Herencia Básica
Muestra cómo una clase hereda de otra usando `extends`.

**Compilación y ejecución:**
```bash
javac Ejemplo01_HerenciaBasica.java
java Ejemplo01_HerenciaBasica
```

### Ejemplo 2: Palabra clave 'super'
Explica cómo usar `super` para acceder a miembros de la clase padre.

**Compilación y ejecución:**
```bash
javac Ejemplo02_Super.java
java Ejemplo02_Super
```

### Ejemplo 3: Sobrescritura de Métodos (Override)
Demuestra cómo sobrescribir métodos heredados usando `@Override`.

**Compilación y ejecución:**
```bash
javac Ejemplo03_Override.java
java Ejemplo03_Override
```

### Ejemplo 4: Polimorfismo
Muestra cómo tratar objetos de subclases como objetos de la superclase.

**Compilación y ejecución:**
```bash
javac Ejemplo04_Polimorfismo.java
java Ejemplo04_Polimorfismo
```

### Ejemplo 5: Operador instanceof
Explica cómo verificar el tipo de un objeto en tiempo de ejecución.

**Compilación y ejecución:**
```bash
javac Ejemplo05_Instanceof.java
java Ejemplo05_Instanceof
```

### Ejemplo 6: Jerarquía de Herencia
Muestra múltiples niveles de herencia (abuelo-padre-hijo).

**Compilación y ejecución:**
```bash
javac Ejemplo06_HerenciaMultiple.java
java Ejemplo06_HerenciaMultiple
```

### Ejemplo 7: Palabra clave 'final'
Explica cómo usar `final` para prevenir herencia o sobrescritura.

**Compilación y ejecución:**
```bash
javac Ejemplo07_Final.java
java Ejemplo07_Final
```

### Ejemplo 8: Clase Object
Demuestra que todas las clases heredan de Object y sus métodos.

**Compilación y ejecución:**
```bash
javac Ejemplo08_Object.java
java Ejemplo08_Object
```

### Ejemplo 9: Composición vs Herencia
Muestra la diferencia entre "tiene un" (composición) y "es un" (herencia).

**Compilación y ejecución:**
```bash
javac Ejemplo09_Composicion.java
java Ejemplo09_Composicion
```

### Ejemplo 10: Polimorfismo Avanzado
Ejemplo completo combinando herencia y polimorfismo.

**Compilación y ejecución:**
```bash
javac Ejemplo10_PolimorfismoAvanzado.java
java Ejemplo10_PolimorfismoAvanzado
```

## Conceptos Clave

1. **Herencia**: Permite que una clase herede atributos y métodos de otra
2. **extends**: Palabra clave para heredar de una clase
3. **super**: Referencia a la clase padre
4. **Override**: Sobrescribir un método heredado
5. **Polimorfismo**: Tratar objetos de diferentes clases de manera uniforme
6. **instanceof**: Verificar el tipo de un objeto
7. **final**: Prevenir herencia o sobrescritura
8. **Object**: Clase base de todas las clases en Java
9. **Composición**: "Tiene un" - preferir sobre herencia cuando sea posible
10. **Herencia**: "Es un" - usar cuando hay relación is-a

## Reglas de Herencia

- Java solo permite herencia simple (una clase solo puede heredar de una)
- Los constructores no se heredan
- Los métodos privados no se heredan
- Se puede acceder a miembros protected desde subclases

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 8: Interfaces y Clases Abstractas**.


