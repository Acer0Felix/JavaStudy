package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;

/**
 * Ejemplo 1: Hola Mundo con GWT
 * 
 * Este es el ejemplo más básico de una aplicación GWT.
 * Muestra cómo crear un EntryPoint y agregar widgets al DOM.
 */
public class Ejemplo01_HolaMundo implements EntryPoint {

    @Override
    public void onModuleLoad() {
        // Crear un Label (etiqueta) con el texto "Hola Mundo"
        Label label = new Label("¡Hola Mundo desde GWT!");
        
        // Agregar estilos CSS
        label.addStyleName("gwt-label");
        label.setStyleName("hola-mundo");
        
        // Agregar el widget al contenedor raíz (div con id="root")
        RootPanel.get("root").add(label);
        
        // También podemos agregar directamente al body
        // RootPanel.get().add(label);
    }
}

