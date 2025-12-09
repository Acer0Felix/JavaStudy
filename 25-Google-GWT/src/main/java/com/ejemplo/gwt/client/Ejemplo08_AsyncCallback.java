package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.Timer;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 8: AsyncCallback y Operaciones Asíncronas
 * 
 * Demuestra cómo trabajar con operaciones asíncronas en GWT:
 * - AsyncCallback: para manejar llamadas RPC asíncronas
 * - Timer: para ejecutar código después de un delay
 * - Simulación de llamadas al servidor
 */
public class Ejemplo08_AsyncCallback implements EntryPoint {

    @Override
    public void onModuleLoad() {
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(20);
        panel.addStyleName("async-panel");
        
        Label titulo = new Label("Operaciones Asíncronas en GWT");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // Ejemplo 1: Timer
        HTML seccionTimer = new HTML("<h3>1. Timer (Ejecución Retardada)</h3>");
        panel.add(seccionTimer);
        
        Label labelTimer = new Label("Espera 3 segundos...");
        labelTimer.addStyleName("resultado");
        Button botonTimer = new Button("Iniciar Timer");
        
        botonTimer.addClickHandler(event -> {
            labelTimer.setText("Timer iniciado, esperando 3 segundos...");
            botonTimer.setEnabled(false);
            
            new Timer() {
                @Override
                public void run() {
                    labelTimer.setText("¡Timer completado después de 3 segundos!");
                    botonTimer.setEnabled(true);
                }
            }.schedule(3000); // 3000 milisegundos = 3 segundos
        });
        
        panel.add(botonTimer);
        panel.add(labelTimer);
        
        // Ejemplo 2: AsyncCallback (simulado)
        HTML seccionAsync = new HTML("<h3>2. AsyncCallback (Simulación de RPC)</h3>");
        panel.add(seccionAsync);
        
        Label labelAsync = new Label();
        labelAsync.addStyleName("resultado");
        Button botonAsync = new Button("Llamar al Servidor (Simulado)");
        
        botonAsync.addClickHandler(event -> {
            labelAsync.setText("Enviando petición al servidor...");
            botonAsync.setEnabled(false);
            
            // Simular una llamada asíncrona al servidor
            simularLlamadaServidor(new AsyncCallback<String>() {
                @Override
                public void onSuccess(String resultado) {
                    labelAsync.setText("Respuesta del servidor: " + resultado);
                    botonAsync.setEnabled(true);
                }
                
                @Override
                public void onFailure(Throwable caught) {
                    labelAsync.setText("Error: " + caught.getMessage());
                    botonAsync.setEnabled(true);
                }
            });
        });
        
        panel.add(botonAsync);
        panel.add(labelAsync);
        
        // Ejemplo 3: Múltiples llamadas asíncronas
        HTML seccionMultiple = new HTML("<h3>3. Múltiples Llamadas Asíncronas</h3>");
        panel.add(seccionMultiple);
        
        Label labelMultiple = new Label();
        labelMultiple.addStyleName("resultado");
        Button botonMultiple = new Button("Ejecutar 3 Tareas Asíncronas");
        
        botonMultiple.addClickHandler(event -> {
            labelMultiple.setText("Ejecutando tareas...");
            botonMultiple.setEnabled(false);
            
            final int[] tareasCompletadas = {0};
            final StringBuilder resultados = new StringBuilder();
            
            // Tarea 1
            simularLlamadaServidor("Tarea 1", new AsyncCallback<String>() {
                @Override
                public void onSuccess(String resultado) {
                    resultados.append(resultado).append(" ");
                    tareasCompletadas[0]++;
                    if (tareasCompletadas[0] == 3) {
                        labelMultiple.setText("Todas las tareas completadas: " + resultados.toString());
                        botonMultiple.setEnabled(true);
                    }
                }
                
                @Override
                public void onFailure(Throwable caught) {
                    labelMultiple.setText("Error en tarea: " + caught.getMessage());
                    botonMultiple.setEnabled(true);
                }
            });
            
            // Tarea 2
            simularLlamadaServidor("Tarea 2", new AsyncCallback<String>() {
                @Override
                public void onSuccess(String resultado) {
                    resultados.append(resultado).append(" ");
                    tareasCompletadas[0]++;
                    if (tareasCompletadas[0] == 3) {
                        labelMultiple.setText("Todas las tareas completadas: " + resultados.toString());
                        botonMultiple.setEnabled(true);
                    }
                }
                
                @Override
                public void onFailure(Throwable caught) {
                    labelMultiple.setText("Error en tarea: " + caught.getMessage());
                    botonMultiple.setEnabled(true);
                }
            });
            
            // Tarea 3
            simularLlamadaServidor("Tarea 3", new AsyncCallback<String>() {
                @Override
                public void onSuccess(String resultado) {
                    resultados.append(resultado).append(" ");
                    tareasCompletadas[0]++;
                    if (tareasCompletadas[0] == 3) {
                        labelMultiple.setText("Todas las tareas completadas: " + resultados.toString());
                        botonMultiple.setEnabled(true);
                    }
                }
                
                @Override
                public void onFailure(Throwable caught) {
                    labelMultiple.setText("Error en tarea: " + caught.getMessage());
                    botonMultiple.setEnabled(true);
                }
            });
        });
        
        panel.add(botonMultiple);
        panel.add(labelMultiple);
        
        RootPanel.get("root").add(panel);
    }
    
    /**
     * Simula una llamada asíncrona al servidor
     */
    private void simularLlamadaServidor(AsyncCallback<String> callback) {
        simularLlamadaServidor("Operación", callback);
    }
    
    /**
     * Simula una llamada asíncrona al servidor con un nombre de tarea
     */
    private void simularLlamadaServidor(String nombreTarea, AsyncCallback<String> callback) {
        // Simular un delay aleatorio entre 1 y 3 segundos
        int delay = 1000 + (int)(Math.random() * 2000);
        
        new Timer() {
            @Override
            public void run() {
                // Simular éxito o fallo aleatorio (90% éxito)
                if (Math.random() > 0.1) {
                    callback.onSuccess(nombreTarea + " completada");
                } else {
                    callback.onFailure(new Exception("Error simulado en " + nombreTarea));
                }
            }
        }.schedule(delay);
    }
}

