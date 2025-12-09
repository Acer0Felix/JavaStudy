# Tema 25: Google Web Toolkit (GWT)

Este tema cubre el desarrollo de aplicaciones web usando Google Web Toolkit (GWT), un framework que permite desarrollar aplicaciones web ricas en Java que se compilan a JavaScript optimizado.

## ¿Qué es GWT?

Google Web Toolkit (GWT) es un framework de desarrollo de código abierto que permite a los desarrolladores crear y mantener aplicaciones JavaScript complejas usando Java. GWT compila el código Java a JavaScript optimizado, permitiendo escribir aplicaciones web de alto rendimiento.

## Contenido del Tema

- Hola Mundo con GWT
- Widgets básicos (Label, TextBox, Button)
- Manejo de eventos
- Layouts y paneles
- ListBox y widgets de selección
- CheckBox y RadioButton
- Tablas dinámicas
- Operaciones asíncronas (AsyncCallback)
- Historial del navegador
- Aplicación completa

## Prerequisitos

- Java JDK 11 o superior
- Maven 3.6 o superior
- Conocimientos básicos de Java
- Conocimientos básicos de HTML/CSS

## Configuración del Proyecto

Este proyecto usa Maven para la gestión de dependencias. El archivo `pom.xml` incluye todas las dependencias necesarias de GWT.

### Estructura del Proyecto

```
25-Google-GWT/
├── pom.xml                                    # Configuración Maven
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ejemplo/gwt/
│   │   │       ├── client/                   # Código del cliente (se compila a JS)
│   │   │       │   ├── Ejemplo01_HolaMundo.java
│   │   │       │   ├── Ejemplo02_WidgetsBasicos.java
│   │   │       │   └── ...
│   │   │       └── shared/                   # Código compartido
│   │   ├── resources/
│   │   │   └── com/ejemplo/gwt/
│   │   │       └── EjemploGWT.gwt.xml        # Módulo GWT
│   │   └── webapp/
│   │       ├── Ejemplo01_HolaMundo.html      # Páginas HTML
│   │       ├── Ejemplo02_WidgetsBasicos.html
│   │       ├── EjemploGWT.css                # Estilos CSS
│   │       └── WEB-INF/
│   │           └── web.xml                   # Configuración web
└── README.md
```

## Compilación y Ejecución

### 1. Compilar el proyecto

```bash
cd 25-Google-GWT
mvn clean compile
```

### 2. Compilar GWT (genera JavaScript)

```bash
mvn gwt:compile
```

### 3. Ejecutar en modo desarrollo (Super Dev Mode)

```bash
mvn gwt:devmode
```

O si prefieres usar el modo de desarrollo tradicional:

```bash
mvn gwt:run
```

### 4. Ejecutar en modo producción

Primero compila:

```bash
mvn clean package
```

Luego despliega el archivo WAR generado en `target/gwt-ejemplos-1.0.0.war` en un servidor de aplicaciones como Tomcat.

## Ejemplos Incluidos

### Ejemplo 1: Hola Mundo

El ejemplo más básico de una aplicación GWT. Muestra cómo crear un EntryPoint y agregar widgets al DOM.

**Archivos:**
- `Ejemplo01_HolaMundo.java`
- `Ejemplo01_HolaMundo.html`

**Conceptos clave:**
- EntryPoint: punto de entrada de la aplicación
- RootPanel: contenedor raíz para widgets
- Label: widget para mostrar texto

**Para ejecutar este ejemplo:**
1. Edita `EjemploGWT.gwt.xml` y cambia el entry-point a:
   ```xml
   <entry-point class='com.ejemplo.gwt.client.Ejemplo01_HolaMundo'/>
   ```
2. Compila y ejecuta el proyecto
3. Abre `Ejemplo01_HolaMundo.html` en el navegador

### Ejemplo 2: Widgets Básicos

Demuestra el uso de widgets básicos como Label, TextBox y Button, y cómo manejar eventos de clic.

**Archivos:**
- `Ejemplo02_WidgetsBasicos.java`
- `Ejemplo02_WidgetsBasicos.html`

**Conceptos clave:**
- TextBox: campo de entrada de texto
- Button: botón interactivo
- ClickHandler: manejador de eventos de clic
- VerticalPanel: panel que organiza widgets verticalmente

### Ejemplo 3: Eventos

Muestra diferentes tipos de eventos y cómo manejarlos:
- ClickEvent: eventos de clic
- KeyUpEvent: eventos de teclado
- Múltiples manejadores de eventos

**Archivos:**
- `Ejemplo03_Eventos.java`
- `Ejemplo03_Eventos.html`

**Conceptos clave:**
- ClickHandler: para eventos de clic
- KeyUpHandler: para eventos de teclado
- KeyCodes: constantes para códigos de teclas
- Lambda expressions: para manejadores de eventos (Java 8+)

### Ejemplo 4: Layouts

Demuestra diferentes tipos de paneles para organizar widgets:
- VerticalPanel: organiza widgets verticalmente
- HorizontalPanel: organiza widgets horizontalmente
- FlowPanel: organiza widgets en flujo
- DockPanel: organiza widgets en posiciones específicas

**Archivos:**
- `Ejemplo04_Layouts.java`
- `Ejemplo04_Layouts.html`

**Conceptos clave:**
- Diferentes tipos de paneles
- Anidación de paneles
- Spacing y padding

### Ejemplo 5: ListBox

Demuestra el uso de ListBox (lista desplegable) con:
- Selección simple
- Selección múltiple
- ListBox dinámico (agregar/eliminar elementos)

**Archivos:**
- `Ejemplo05_ListBox.java`
- `Ejemplo05_ListBox.html`

**Conceptos clave:**
- ListBox: lista desplegable
- ChangeHandler: para cambios de selección
- Métodos: addItem(), removeItem(), getSelectedIndex()

### Ejemplo 6: CheckBox y RadioButton

Demuestra el uso de:
- CheckBox: casillas de verificación (selección múltiple)
- RadioButton: botones de radio (selección única dentro de un grupo)

**Archivos:**
- `Ejemplo06_CheckBoxRadioButton.java`
- `Ejemplo06_CheckBoxRadioButton.html`

**Conceptos clave:**
- CheckBox: para selecciones múltiples
- RadioButton: para selección única
- Grupos de RadioButton (mismo nombre)
- ValueChangeHandler: para cambios de valor

### Ejemplo 7: Tablas

Crea tablas dinámicas usando FlexTable:
- Agregar filas dinámicamente
- Eliminar filas
- Estilizar filas y columnas

**Archivos:**
- `Ejemplo07_Tabla.java`
- `Ejemplo07_Tabla.html`

**Conceptos clave:**
- FlexTable: tabla flexible y dinámica
- getRowCount(), removeRow()
- RowFormatter: para estilizar filas
- getCellForEvent(): para obtener la celda de un evento

### Ejemplo 8: AsyncCallback

Demuestra operaciones asíncronas:
- Timer: para ejecutar código después de un delay
- AsyncCallback: para manejar llamadas RPC asíncronas
- Simulación de llamadas al servidor

**Archivos:**
- `Ejemplo08_AsyncCallback.java`
- `Ejemplo08_AsyncCallback.html`

**Conceptos clave:**
- Timer: para ejecución retardada
- AsyncCallback: interfaz para operaciones asíncronas
- onSuccess(): método llamado cuando la operación tiene éxito
- onFailure(): método llamado cuando la operación falla

### Ejemplo 9: Historial

Demuestra cómo usar la API de Historial de GWT:
- Navegar entre diferentes "páginas" sin recargar
- Usar los botones de atrás/adelante del navegador
- Actualizar la URL sin recargar la página

**Archivos:**
- `Ejemplo09_Historial.java`
- `Ejemplo09_Historial.html`

**Conceptos clave:**
- History: API para manejar el historial del navegador
- History.newItem(): para cambiar la URL
- ValueChangeHandler: para detectar cambios en el historial
- History.getToken(): para obtener el token actual

### Ejemplo 10: Aplicación Completa

Una aplicación completa que combina múltiples conceptos:
- Formulario de registro de usuarios
- Validación de entrada
- Tabla para mostrar datos
- Múltiples widgets y layouts
- Manejo de eventos

**Archivos:**
- `Ejemplo10_AplicacionCompleta.java`
- `Ejemplo10_AplicacionCompleta.html`

**Conceptos clave:**
- Integración de múltiples widgets
- Validación de formularios
- Gestión de estado de la aplicación
- Diseño responsive

## Conceptos Clave de GWT

### 1. EntryPoint

Cada aplicación GWT debe tener al menos una clase que implemente `EntryPoint`. El método `onModuleLoad()` se ejecuta cuando el módulo se carga.

```java
public class MiAplicacion implements EntryPoint {
    @Override
    public void onModuleLoad() {
        // Código que se ejecuta al cargar
    }
}
```

### 2. Widgets

Los widgets son componentes UI reutilizables. GWT proporciona muchos widgets predefinidos:
- Label, Button, TextBox, ListBox, CheckBox, RadioButton
- FlexTable, HTML, Image, etc.

### 3. Paneles

Los paneles son contenedores que organizan widgets:
- VerticalPanel, HorizontalPanel, FlowPanel
- DockPanel, Grid, AbsolutePanel

### 4. Eventos

GWT usa el patrón de eventos para manejar interacciones del usuario:
- ClickHandler, KeyUpHandler, ChangeHandler
- ValueChangeHandler, FocusHandler, etc.

### 5. RootPanel

`RootPanel` es el contenedor raíz donde se agregan widgets. Puedes obtenerlo por ID del elemento HTML:

```java
RootPanel.get("root").add(widget);
```

### 6. Estilos CSS

Puedes agregar estilos CSS a los widgets:

```java
widget.addStyleName("mi-clase-css");
widget.setStyleName("otra-clase");
```

### 7. AsyncCallback

Para operaciones asíncronas (como llamadas RPC al servidor):

```java
service.miMetodo(parametro, new AsyncCallback<String>() {
    @Override
    public void onSuccess(String resultado) {
        // Manejar éxito
    }
    
    @Override
    public void onFailure(Throwable caught) {
        // Manejar error
    }
});
```

## Cambiar entre Ejemplos

Para ejecutar un ejemplo diferente, edita el archivo `EjemploGWT.gwt.xml` y cambia el entry-point:

```xml
<entry-point class='com.ejemplo.gwt.client.Ejemplo02_WidgetsBasicos'/>
```

Luego recompila el proyecto.

## Desarrollo con GWT

### Super Dev Mode

El Super Dev Mode permite desarrollo rápido sin recompilar constantemente. Es la forma recomendada de desarrollar con GWT.

### Compilación de Producción

La compilación de producción optimiza el código JavaScript generado, eliminando código no utilizado y minificando el resultado.

## Recursos Adicionales

- [Documentación oficial de GWT](http://www.gwtproject.org/)
- [Tutoriales de GWT](http://www.gwtproject.org/doc/latest/tutorial/gettingstarted.html)
- [API Reference de GWT](http://www.gwtproject.org/javadoc/latest/)

## Notas Importantes

1. **Código del Cliente vs Servidor**: El código en el paquete `client` se compila a JavaScript y se ejecuta en el navegador. El código del servidor se ejecuta en el servidor.

2. **JRE Emulation**: GWT solo soporta un subconjunto de las clases de Java estándar. Consulta la documentación para ver qué clases están disponibles.

3. **JavaScript Nativo**: Puedes usar JavaScript nativo mediante JSNI (JavaScript Native Interface) si es necesario.

4. **RPC**: GWT proporciona un sistema RPC para comunicación cliente-servidor, pero en este curso nos enfocamos en el lado del cliente.

## Siguiente Tema

Una vez dominados estos conceptos de GWT, puedes continuar explorando:
- GWT RPC (Remote Procedure Call)
- Integración con servidores (Spring, JAX-RS)
- Testing de aplicaciones GWT
- Optimización y despliegue

