package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.event.logical.shared.ValueChangeEvent;
import com.google.gwt.event.logical.shared.ValueChangeHandler;
import com.google.gwt.user.client.History;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 9: Historial del Navegador (History API)
 * 
 * Demuestra cómo usar la API de Historial de GWT para:
 * - Navegar entre diferentes "páginas" sin recargar
 * - Usar los botones de atrás/adelante del navegador
 * - Actualizar la URL sin recargar la página
 */
public class Ejemplo09_Historial implements EntryPoint {

    private Label contenidoLabel;
    private VerticalPanel panelNavegacion;

    @Override
    public void onModuleLoad() {
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(15);
        panel.addStyleName("historial-panel");
        
        Label titulo = new Label("Historial del Navegador en GWT");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // Panel de navegación
        panelNavegacion = new VerticalPanel();
        panelNavegacion.setSpacing(10);
        
        Button botonInicio = new Button("Inicio");
        Button botonAcerca = new Button("Acerca de");
        Button botonContacto = new Button("Contacto");
        Button botonProductos = new Button("Productos");
        
        // Agregar manejadores de clic que actualizan el historial
        botonInicio.addClickHandler(event -> History.newItem("inicio"));
        botonAcerca.addClickHandler(event -> History.newItem("acerca"));
        botonContacto.addClickHandler(event -> History.newItem("contacto"));
        botonProductos.addClickHandler(event -> History.newItem("productos"));
        
        panelNavegacion.add(botonInicio);
        panelNavegacion.add(botonAcerca);
        panelNavegacion.add(botonContacto);
        panelNavegacion.add(botonProductos);
        
        panel.add(panelNavegacion);
        
        // Label para mostrar el contenido
        contenidoLabel = new Label();
        contenidoLabel.addStyleName("contenido");
        contenidoLabel.setStyleName("contenido-historial");
        panel.add(contenidoLabel);
        
        // Manejador de cambios en el historial
        History.addValueChangeHandler(new ValueChangeHandler<String>() {
            @Override
            public void onValueChange(ValueChangeEvent<String> event) {
                String token = event.getValue();
                mostrarContenido(token);
            }
        });
        
        // Manejar el token inicial
        String tokenInicial = History.getToken();
        if (tokenInicial.isEmpty()) {
            History.newItem("inicio");
        } else {
            mostrarContenido(tokenInicial);
        }
        
        RootPanel.get("root").add(panel);
    }
    
    private void mostrarContenido(String token) {
        String contenido = "";
        String titulo = "";
        
        switch (token) {
            case "inicio":
                titulo = "Página de Inicio";
                contenido = "Bienvenido a la página de inicio. " +
                           "Esta es una demostración del uso del historial en GWT. " +
                           "Puedes usar los botones de atrás/adelante del navegador.";
                break;
            case "acerca":
                titulo = "Acerca de";
                contenido = "Esta es la página 'Acerca de'. " +
                           "GWT permite crear aplicaciones web ricas usando Java. " +
                           "El historial permite navegar sin recargar la página.";
                break;
            case "contacto":
                titulo = "Contacto";
                contenido = "Página de contacto. " +
                           "Puedes contactarnos a través de email o teléfono. " +
                           "Observa cómo la URL cambia sin recargar la página.";
                break;
            case "productos":
                titulo = "Productos";
                contenido = "Lista de productos disponibles. " +
                           "Cada vez que cambias de página, el historial se actualiza " +
                           "y puedes usar los botones del navegador.";
                break;
            default:
                titulo = "Página no encontrada";
                contenido = "La página '" + token + "' no existe.";
        }
        
        contenidoLabel.setHTML("<h2>" + titulo + "</h2><p>" + contenido + "</p>");
        contenidoLabel.addStyleName("contenido-activo");
    }
}

