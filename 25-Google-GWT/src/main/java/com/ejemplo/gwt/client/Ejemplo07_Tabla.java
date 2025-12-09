package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.FlexTable;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.TextBox;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 7: Tablas en GWT
 * 
 * Demuestra el uso de FlexTable para crear tablas dinámicas
 * con filas y columnas que se pueden modificar en tiempo de ejecución.
 */
public class Ejemplo07_Tabla implements EntryPoint {

    private FlexTable tabla;
    private int contadorFilas = 0;

    @Override
    public void onModuleLoad() {
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(15);
        panel.addStyleName("tabla-panel");
        
        Label titulo = new Label("Ejemplo de Tablas en GWT");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // Crear una tabla
        tabla = new FlexTable();
        tabla.addStyleName("tabla-ejemplo");
        tabla.setBorderWidth(1);
        tabla.setCellPadding(5);
        tabla.setCellSpacing(0);
        
        // Agregar encabezados
        tabla.setHTML(0, 0, "<b>ID</b>");
        tabla.setHTML(0, 1, "<b>Nombre</b>");
        tabla.setHTML(0, 2, "<b>Email</b>");
        tabla.setHTML(0, 3, "<b>Acciones</b>");
        
        // Estilizar la fila de encabezado
        tabla.getRowFormatter().addStyleName(0, "encabezado-tabla");
        
        // Agregar algunas filas de ejemplo
        agregarFila(1, "Juan Pérez", "juan@example.com");
        agregarFila(2, "María García", "maria@example.com");
        agregarFila(3, "Carlos López", "carlos@example.com");
        
        panel.add(tabla);
        
        // Formulario para agregar nuevas filas
        HTML seccionFormulario = new HTML("<h3>Agregar nueva fila</h3>");
        panel.add(seccionFormulario);
        
        VerticalPanel formulario = new VerticalPanel();
        formulario.setSpacing(10);
        
        Label labelNombre = new Label("Nombre:");
        TextBox textBoxNombre = new TextBox();
        textBoxNombre.setWidth("200px");
        
        Label labelEmail = new Label("Email:");
        TextBox textBoxEmail = new TextBox();
        textBoxEmail.setWidth("200px");
        
        Button botonAgregar = new Button("Agregar fila");
        Label mensaje = new Label();
        mensaje.addStyleName("mensaje");
        
        botonAgregar.addClickHandler(event -> {
            String nombre = textBoxNombre.getText().trim();
            String email = textBoxEmail.getText().trim();
            
            if (nombre.isEmpty() || email.isEmpty()) {
                mensaje.setText("Por favor, completa todos los campos");
                mensaje.addStyleName("error");
            } else {
                contadorFilas++;
                agregarFila(contadorFilas, nombre, email);
                textBoxNombre.setText("");
                textBoxEmail.setText("");
                mensaje.setText("Fila agregada exitosamente");
                mensaje.removeStyleName("error");
                mensaje.addStyleName("exito");
            }
        });
        
        formulario.add(labelNombre);
        formulario.add(textBoxNombre);
        formulario.add(labelEmail);
        formulario.add(textBoxEmail);
        formulario.add(botonAgregar);
        formulario.add(mensaje);
        
        panel.add(formulario);
        
        RootPanel.get("root").add(panel);
    }
    
    private void agregarFila(int id, String nombre, String email) {
        int fila = tabla.getRowCount();
        tabla.setText(fila, 0, String.valueOf(id));
        tabla.setText(fila, 1, nombre);
        tabla.setText(fila, 2, email);
        
        // Botón para eliminar la fila
        Button botonEliminar = new Button("Eliminar");
        botonEliminar.addClickHandler(event -> {
            int filaAEliminar = tabla.getCellForEvent(event).getRowIndex();
            tabla.removeRow(filaAEliminar);
        });
        
        tabla.setWidget(fila, 3, botonEliminar);
        
        // Alternar colores de fila para mejor legibilidad
        if (fila % 2 == 0) {
            tabla.getRowFormatter().addStyleName(fila, "fila-par");
        } else {
            tabla.getRowFormatter().addStyleName(fila, "fila-impar");
        }
    }
}

