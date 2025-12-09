# Tema 11: Programación Multihilo

Este tema cubre la programación concurrente y multihilo en Java.

## Contenido del Tema

- Thread básico
- Implementar Runnable
- Sincronización
- wait() y notify()
- ExecutorService
- Colecciones concurrentes
- CompletableFuture
- Clases atómicas
- CountDownLatch
- Deadlock y prevención

## Ejemplos Incluidos

### Ejemplo 1: Thread Básico
Muestra cómo crear threads extendiendo la clase Thread.

**Compilación y ejecución:**
```bash
javac Ejemplo01_ThreadBasico.java
java Ejemplo01_ThreadBasico
```

### Ejemplo 2: Implementar Runnable
Explica cómo crear threads implementando la interfaz Runnable.

**Compilación y ejecución:**
```bash
javac Ejemplo02_Runnable.java
java Ejemplo02_Runnable
```

### Ejemplo 3: Sincronización
Demuestra el uso de synchronized para evitar condiciones de carrera.

**Compilación y ejecución:**
```bash
javac Ejemplo03_Sincronizacion.java
java Ejemplo03_Sincronizacion
```

### Ejemplo 4: wait() y notify()
Muestra comunicación entre threads usando wait/notify.

**Compilación y ejecución:**
```bash
javac Ejemplo04_WaitNotify.java
java Ejemplo04_WaitNotify
```

### Ejemplo 5: ExecutorService
Explica cómo usar pools de threads con ExecutorService.

**Compilación y ejecución:**
```bash
javac Ejemplo05_ExecutorService.java
java Ejemplo05_ExecutorService
```

### Ejemplo 6: Colecciones Concurrentes
Demuestra colecciones thread-safe como ConcurrentHashMap.

**Compilación y ejecución:**
```bash
javac Ejemplo06_ConcurrentCollections.java
java Ejemplo06_ConcurrentCollections
```

### Ejemplo 7: CompletableFuture
Muestra programación asíncrona con CompletableFuture (Java 8+).

**Compilación y ejecución:**
```bash
javac Ejemplo07_CompletableFuture.java
java Ejemplo07_CompletableFuture
```

### Ejemplo 8: Clases Atómicas
Explica operaciones atómicas thread-safe.

**Compilación y ejecución:**
```bash
javac Ejemplo08_Atomic.java
java Ejemplo08_Atomic
```

### Ejemplo 9: CountDownLatch
Demuestra sincronización de threads con CountDownLatch.

**Compilación y ejecución:**
```bash
javac Ejemplo09_CountDownLatch.java
java Ejemplo09_CountDownLatch
```

### Ejemplo 10: Deadlock
Muestra un ejemplo de deadlock y cómo evitarlo.

**Compilación y ejecución:**
```bash
javac Ejemplo10_Deadlock.java
java Ejemplo10_Deadlock
```

## Conceptos Clave

1. **Thread**: Unidad de ejecución independiente
2. **Runnable**: Interfaz para definir tareas ejecutables
3. **synchronized**: Sincronización de acceso a recursos compartidos
4. **wait/notify**: Comunicación entre threads
5. **ExecutorService**: Pool de threads para gestionar tareas
6. **Colecciones Concurrentes**: Thread-safe collections
7. **CompletableFuture**: Programación asíncrona
8. **Atomic**: Operaciones atómicas
9. **CountDownLatch**: Sincronización con contador
10. **Deadlock**: Bloqueo mutuo entre threads

## Buenas Prácticas

1. Preferir ExecutorService sobre Thread directo
2. Usar colecciones concurrentes cuando sea necesario
3. Evitar deadlocks adquiriendo locks en orden consistente
4. Usar CompletableFuture para operaciones asíncronas
5. Minimizar el uso de synchronized cuando sea posible

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 12: Programación Funcional**.


