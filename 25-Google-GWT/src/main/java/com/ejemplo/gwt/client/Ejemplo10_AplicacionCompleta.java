package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.FlexTable;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.HorizontalPanel;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.ListBox;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.TextBox;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 10: Aplicación Completa
 * 
 * Una aplicación completa que combina múltiples conceptos de GWT:
 * - Formulario de registro de usuarios
 * - Validación de entrada
 * - Tabla para mostrar datos
 * - Múltiples widgets y layouts
 * - Manejo de eventos
 */
public class Ejemplo10_AplicacionCompleta implements EntryPoint {

    private FlexTable tablaUsuarios;
    private int contadorUsuarios = 0;

    @Override
    public void onModuleLoad() {
        VerticalPanel mainPanel = new VerticalPanel();
        mainPanel.setSpacing(20);
        mainPanel.addStyleName("app-completa");
        
        // Encabezado
        HTML encabezado = new HTML("<h1>Sistema de Registro de Usuarios</h1>");
        encabezado.addStyleName("encabezado");
        mainPanel.add(encabezado);
        
        // Panel principal con dos columnas
        HorizontalPanel panelPrincipal = new HorizontalPanel();
        panelPrincipal.setSpacing(20);
        panelPrincipal.setWidth("100%");
        
        // Columna izquierda: Formulario
        VerticalPanel panelFormulario = new VerticalPanel();
        panelFormulario.setSpacing(15);
        panelFormulario.setWidth("400px");
        panelFormulario.addStyleName("panel-formulario");
        
        HTML tituloFormulario = new HTML("<h2>Registrar Nuevo Usuario</h2>");
        panelFormulario.add(tituloFormulario);
        
        // Campos del formulario
        Label labelNombre = new Label("Nombre completo:");
        TextBox textBoxNombre = new TextBox();
        textBoxNombre.setWidth("100%");
        
        Label labelEmail = new Label("Email:");
        TextBox textBoxEmail = new TextBox();
        textBoxEmail.setWidth("100%");
        
        Label labelEdad = new Label("Edad:");
        TextBox textBoxEdad = new TextBox();
        textBoxEdad.setWidth("100%");
        
        Label labelPais = new Label("País:");
        ListBox listBoxPais = new ListBox();
        listBoxPais.setWidth("100%");
        listBoxPais.addItem("Selecciona un país...", "");
        listBoxPais.addItem("España", "ES");
        listBoxPais.addItem("México", "MX");
        listBoxPais.addItem("Argentina", "AR");
        listBoxPais.addItem("Colombia", "CO");
        listBoxPais.addItem("Chile", "CL");
        listBoxPais.addItem("Perú", "PE");
        
        Label labelRol = new Label("Rol:");
        ListBox listBoxRol = new ListBox();
        listBoxRol.setWidth("100%");
        listBoxRol.addItem("Usuario");
        listBoxRol.addItem("Administrador");
        listBoxRol.addItem("Editor");
        
        // Botones
        HorizontalPanel panelBotones = new HorizontalPanel();
        panelBotones.setSpacing(10);
        
        Button botonRegistrar = new Button("Registrar");
        botonRegistrar.addStyleName("boton-primario");
        
        Button botonLimpiar = new Button("Limpiar");
        botonLimpiar.addStyleName("boton-secundario");
        
        panelBotones.add(botonRegistrar);
        panelBotones.add(botonLimpiar);
        
        // Mensaje de resultado
        Label mensaje = new Label();
        mensaje.addStyleName("mensaje");
        
        // Agregar campos al formulario
        panelFormulario.add(labelNombre);
        panelFormulario.add(textBoxNombre);
        panelFormulario.add(labelEmail);
        panelFormulario.add(textBoxEmail);
        panelFormulario.add(labelEdad);
        panelFormulario.add(textBoxEdad);
        panelFormulario.add(labelPais);
        panelFormulario.add(listBoxPais);
        panelFormulario.add(labelRol);
        panelFormulario.add(listBoxRol);
        panelFormulario.add(panelBotones);
        panelFormulario.add(mensaje);
        
        // Columna derecha: Tabla de usuarios
        VerticalPanel panelTabla = new VerticalPanel();
        panelTabla.setSpacing(10);
        panelTabla.addStyleName("panel-tabla");
        
        HTML tituloTabla = new HTML("<h2>Usuarios Registrados</h2>");
        panelTabla.add(tituloTabla);
        
        tablaUsuarios = new FlexTable();
        tablaUsuarios.addStyleName("tabla-usuarios");
        tablaUsuarios.setBorderWidth(1);
        tablaUsuarios.setCellPadding(8);
        tablaUsuarios.setCellSpacing(0);
        tablaUsuarios.setWidth("100%");
        
        // Encabezados de la tabla
        tablaUsuarios.setHTML(0, 0, "<b>ID</b>");
        tablaUsuarios.setHTML(0, 1, "<b>Nombre</b>");
        tablaUsuarios.setHTML(0, 2, "<b>Email</b>");
        tablaUsuarios.setHTML(0, 3, "<b>Edad</b>");
        tablaUsuarios.setHTML(0, 4, "<b>País</b>");
        tablaUsuarios.setHTML(0, 5, "<b>Rol</b>");
        tablaUsuarios.setHTML(0, 6, "<b>Acciones</b>");
        
        tablaUsuarios.getRowFormatter().addStyleName(0, "encabezado-tabla");
        
        panelTabla.add(tablaUsuarios);
        
        // Agregar paneles al panel principal
        panelPrincipal.add(panelFormulario);
        panelPrincipal.add(panelTabla);
        
        mainPanel.add(panelPrincipal);
        
        // Manejadores de eventos
        botonRegistrar.addClickHandler(event -> {
            String nombre = textBoxNombre.getText().trim();
            String email = textBoxEmail.getText().trim();
            String edadStr = textBoxEdad.getText().trim();
            String pais = listBoxPais.getSelectedValue();
            String rol = listBoxRol.getItemText(listBoxRol.getSelectedIndex());
            
            // Validación
            if (nombre.isEmpty()) {
                mensaje.setText("El nombre es requerido");
                mensaje.addStyleName("error");
                return;
            }
            
            if (email.isEmpty() || !email.contains("@")) {
                mensaje.setText("Email inválido");
                mensaje.addStyleName("error");
                return;
            }
            
            if (edadStr.isEmpty()) {
                mensaje.setText("La edad es requerida");
                mensaje.addStyleName("error");
                return;
            }
            
            try {
                int edad = Integer.parseInt(edadStr);
                if (edad < 0 || edad > 150) {
                    mensaje.setText("La edad debe estar entre 0 y 150");
                    mensaje.addStyleName("error");
                    return;
                }
            } catch (NumberFormatException e) {
                mensaje.setText("La edad debe ser un número");
                mensaje.addStyleName("error");
                return;
            }
            
            if (pais.isEmpty()) {
                mensaje.setText("Debes seleccionar un país");
                mensaje.addStyleName("error");
                return;
            }
            
            // Agregar a la tabla
            contadorUsuarios++;
            agregarUsuarioATabla(contadorUsuarios, nombre, email, edadStr, 
                                listBoxPais.getItemText(listBoxPais.getSelectedIndex()), rol);
            
            // Limpiar formulario
            textBoxNombre.setText("");
            textBoxEmail.setText("");
            textBoxEdad.setText("");
            listBoxPais.setSelectedIndex(0);
            listBoxRol.setSelectedIndex(0);
            
            mensaje.setText("Usuario registrado exitosamente");
            mensaje.removeStyleName("error");
            mensaje.addStyleName("exito");
        });
        
        botonLimpiar.addClickHandler(event -> {
            textBoxNombre.setText("");
            textBoxEmail.setText("");
            textBoxEdad.setText("");
            listBoxPais.setSelectedIndex(0);
            listBoxRol.setSelectedIndex(0);
            mensaje.setText("");
            mensaje.removeStyleName("error");
            mensaje.removeStyleName("exito");
        });
        
        RootPanel.get("root").add(mainPanel);
    }
    
    private void agregarUsuarioATabla(int id, String nombre, String email, 
                                      String edad, String pais, String rol) {
        int fila = tablaUsuarios.getRowCount();
        tablaUsuarios.setText(fila, 0, String.valueOf(id));
        tablaUsuarios.setText(fila, 1, nombre);
        tablaUsuarios.setText(fila, 2, email);
        tablaUsuarios.setText(fila, 3, edad);
        tablaUsuarios.setText(fila, 4, pais);
        tablaUsuarios.setText(fila, 5, rol);
        
        Button botonEliminar = new Button("Eliminar");
        botonEliminar.addClickHandler(event -> {
            int filaAEliminar = tablaUsuarios.getCellForEvent(event).getRowIndex();
            tablaUsuarios.removeRow(filaAEliminar);
        });
        
        tablaUsuarios.setWidget(fila, 6, botonEliminar);
        
        // Alternar colores
        if (fila % 2 == 0) {
            tablaUsuarios.getRowFormatter().addStyleName(fila, "fila-par");
        } else {
            tablaUsuarios.getRowFormatter().addStyleName(fila, "fila-impar");
        }
    }
}

