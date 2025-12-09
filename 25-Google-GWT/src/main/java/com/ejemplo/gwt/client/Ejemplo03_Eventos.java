package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.KeyCodes;
import com.google.gwt.event.dom.client.KeyUpEvent;
import com.google.gwt.event.dom.client.KeyUpHandler;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.TextBox;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 3: Manejo de Eventos en GWT
 * 
 * Demuestra diferentes tipos de eventos:
 * - ClickEvent: cuando se hace clic en un botón
 * - KeyUpEvent: cuando se presiona una tecla
 * - Múltiples manejadores de eventos
 */
public class Ejemplo03_Eventos implements EntryPoint {

    private int contadorClicks = 0;
    private int contadorTeclas = 0;

    @Override
    public void onModuleLoad() {
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(15);
        panel.addStyleName("eventos-panel");
        
        // Título
        Label titulo = new Label("Manejo de Eventos en GWT");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // Sección de eventos de clic
        HTML seccionClic = new HTML("<h3>Eventos de Clic</h3>");
        panel.add(seccionClic);
        
        Button botonClic = new Button("Haz clic aquí");
        Label contadorClicLabel = new Label("Clicks: 0");
        contadorClicLabel.addStyleName("contador");
        
        // Manejador de evento de clic usando clase anónima
        botonClic.addClickHandler(new ClickHandler() {
            @Override
            public void onClick(ClickEvent event) {
                contadorClicks++;
                contadorClicLabel.setText("Clicks: " + contadorClicks);
            }
        });
        
        panel.add(botonClic);
        panel.add(contadorClicLabel);
        
        // Sección de eventos de teclado
        HTML seccionTeclado = new HTML("<h3>Eventos de Teclado</h3>");
        panel.add(seccionTeclado);
        
        Label instrucciones = new Label("Escribe algo y presiona Enter:");
        TextBox textBox = new TextBox();
        textBox.setWidth("300px");
        Label contadorTeclaLabel = new Label("Teclas presionadas: 0");
        contadorTeclaLabel.addStyleName("contador");
        Label mensaje = new Label();
        
        // Manejador de evento de teclado usando lambda (Java 8+)
        textBox.addKeyUpHandler(new KeyUpHandler() {
            @Override
            public void onKeyUp(KeyUpEvent event) {
                contadorTeclas++;
                contadorTeclaLabel.setText("Teclas presionadas: " + contadorTeclas);
                
                // Si se presiona Enter
                if (event.getNativeKeyCode() == KeyCodes.KEY_ENTER) {
                    String texto = textBox.getText();
                    mensaje.setText("Presionaste Enter con el texto: '" + texto + "'");
                    mensaje.addStyleName("mensaje-exito");
                } else {
                    mensaje.removeStyleName("mensaje-exito");
                }
            }
        });
        
        panel.add(instrucciones);
        panel.add(textBox);
        panel.add(contadorTeclaLabel);
        panel.add(mensaje);
        
        // Botón con múltiples manejadores
        HTML seccionMultiple = new HTML("<h3>Múltiples Manejadores</h3>");
        panel.add(seccionMultiple);
        
        Button botonMultiple = new Button("Botón con múltiples acciones");
        Label resultadoMultiple = new Label();
        
        // Primer manejador
        botonMultiple.addClickHandler(event -> {
            resultadoMultiple.setText("Primera acción ejecutada");
        });
        
        // Segundo manejador (se ejecuta también)
        botonMultiple.addClickHandler(event -> {
            resultadoMultiple.setText(resultadoMultiple.getText() + " | Segunda acción ejecutada");
        });
        
        panel.add(botonMultiple);
        panel.add(resultadoMultiple);
        
        RootPanel.get("root").add(panel);
    }
}

