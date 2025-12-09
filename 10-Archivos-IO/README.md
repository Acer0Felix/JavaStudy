# Tema 10: Archivos y I/O

Este tema cubre cómo leer y escribir archivos en Java, tanto de texto como binarios.

## Contenido del Tema

- Leer archivo
- Escribir archivo
- Clase File
- Scanner con archivos
- PrintWriter
- FileInputStream
- FileOutputStream
- Path y Files (NIO)
- Serialización
- Properties

## Ejemplos Incluidos

### Ejemplo 1: Leer Archivo
Muestra cómo leer un archivo de texto usando BufferedReader.

**Compilación y ejecución:**
```bash
javac Ejemplo01_LeerArchivo.java
java Ejemplo01_LeerArchivo
```

**Nota:** Requiere un archivo llamado "archivo.txt" en el directorio actual.

### Ejemplo 2: Escribir Archivo
Explica cómo escribir en un archivo de texto usando BufferedWriter.

**Compilación y ejecución:**
```bash
javac Ejemplo02_EscribirArchivo.java
java Ejemplo02_EscribirArchivo
```

### Ejemplo 3: Clase File
Demuestra operaciones con archivos y directorios usando la clase File.

**Compilación y ejecución:**
```bash
javac Ejemplo03_File.java
java Ejemplo03_File
```

### Ejemplo 4: Scanner con Archivos
Muestra cómo usar Scanner para leer archivos de manera sencilla.

**Compilación y ejecución:**
```bash
javac Ejemplo04_ScannerArchivo.java
java Ejemplo04_ScannerArchivo
```

### Ejemplo 5: PrintWriter
Explica cómo escribir archivos con formato usando PrintWriter.

**Compilación y ejecución:**
```bash
javac Ejemplo05_PrintWriter.java
java Ejemplo05_PrintWriter
```

### Ejemplo 6: FileInputStream
Demuestra lectura de archivos binarios usando FileInputStream.

**Compilación y ejecución:**
```bash
javac Ejemplo06_FileInputStream.java
java Ejemplo06_FileInputStream
```

### Ejemplo 7: FileOutputStream
Muestra escritura de archivos binarios usando FileOutputStream.

**Compilación y ejecución:**
```bash
javac Ejemplo07_FileOutputStream.java
java Ejemplo07_FileOutputStream
```

### Ejemplo 8: Path y Files (NIO)
Explica la API moderna NIO para manejo de archivos (Java 7+).

**Compilación y ejecución:**
```bash
javac Ejemplo08_PathFiles.java
java Ejemplo08_PathFiles
```

### Ejemplo 9: Serialización
Demuestra cómo guardar y cargar objetos usando serialización.

**Compilación y ejecución:**
```bash
javac Ejemplo09_Serializacion.java
java Ejemplo09_Serializacion
```

### Ejemplo 10: Properties
Muestra cómo trabajar con archivos de propiedades.

**Compilación y ejecución:**
```bash
javac Ejemplo10_Properties.java
java Ejemplo10_Properties
```

## Conceptos Clave

1. **FileReader/FileWriter**: Para archivos de texto
2. **BufferedReader/BufferedWriter**: Mejoran el rendimiento con buffer
3. **FileInputStream/FileOutputStream**: Para archivos binarios
4. **Scanner**: Lectura sencilla de archivos de texto
5. **PrintWriter**: Escritura formateada
6. **File**: Operaciones con archivos y directorios
7. **Path/Files**: API moderna NIO (Java 7+)
8. **Serialización**: Guardar/cargar objetos
9. **Properties**: Archivos de configuración
10. **try-with-resources**: Cierre automático de recursos

## Tipos de I/O

- **Texto**: FileReader, FileWriter, Scanner, PrintWriter
- **Binario**: FileInputStream, FileOutputStream
- **Objetos**: ObjectInputStream, ObjectOutputStream
- **NIO**: Path, Files (más moderno y eficiente)

## Buenas Prácticas

1. Siempre usa try-with-resources para cerrar archivos automáticamente
2. Usa BufferedReader/BufferedWriter para mejor rendimiento
3. Maneja excepciones IOException apropiadamente
4. Usa la API NIO (Path/Files) para código nuevo
5. Cierra recursos explícitamente o usa try-with-resources

## Siguiente Tema

Una vez dominados estos conceptos, puedes continuar con el **Tema 11: Programación Multihilo**.


