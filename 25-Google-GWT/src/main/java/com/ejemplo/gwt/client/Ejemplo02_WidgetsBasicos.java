package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.TextBox;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 2: Widgets Básicos de GWT
 * 
 * Demuestra el uso de widgets básicos como:
 * - Label: para mostrar texto
 * - TextBox: para entrada de texto
 * - Button: para botones
 * - FlowPanel y VerticalPanel: para organizar widgets
 */
public class Ejemplo02_WidgetsBasicos implements EntryPoint {

    @Override
    public void onModuleLoad() {
        // Crear un panel vertical para organizar los widgets
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(10);
        panel.addStyleName("widgets-panel");
        
        // Crear un Label
        Label titulo = new Label("Ejemplo de Widgets Básicos");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // Crear un TextBox (campo de texto)
        Label labelNombre = new Label("Ingresa tu nombre:");
        TextBox textBox = new TextBox();
        textBox.setWidth("200px");
        textBox.setPlaceholder("Escribe aquí...");
        
        // Crear un Label para mostrar el resultado
        Label resultado = new Label();
        resultado.addStyleName("resultado");
        
        // Crear un Button
        Button boton = new Button("Saludar");
        boton.addStyleName("boton-primario");
        
        // Agregar todos los widgets al panel
        panel.add(labelNombre);
        panel.add(textBox);
        panel.add(boton);
        panel.add(resultado);
        
        // Agregar un manejador de eventos al botón
        boton.addClickHandler(event -> {
            String nombre = textBox.getText();
            if (nombre.isEmpty()) {
                resultado.setText("Por favor, ingresa tu nombre");
                resultado.addStyleName("error");
            } else {
                resultado.setText("¡Hola, " + nombre + "! Bienvenido a GWT");
                resultado.removeStyleName("error");
                resultado.addStyleName("exito");
            }
        });
        
        // Agregar el panel al contenedor raíz
        RootPanel.get("root").add(panel);
    }
}

