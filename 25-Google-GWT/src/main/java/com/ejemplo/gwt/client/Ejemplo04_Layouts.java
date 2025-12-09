package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.DockPanel;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.HorizontalPanel;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 4: Layouts y Paneles en GWT
 * 
 * Demuestra diferentes tipos de paneles para organizar widgets:
 * - VerticalPanel: organiza widgets verticalmente
 * - HorizontalPanel: organiza widgets horizontalmente
 * - FlowPanel: organiza widgets en flujo (como div)
 * - DockPanel: organiza widgets en posiciones específicas (norte, sur, este, oeste, centro)
 */
public class Ejemplo04_Layouts implements EntryPoint {

    @Override
    public void onModuleLoad() {
        VerticalPanel mainPanel = new VerticalPanel();
        mainPanel.setSpacing(20);
        mainPanel.addStyleName("layouts-main");
        
        // Título
        Label titulo = new Label("Ejemplos de Layouts en GWT");
        titulo.addStyleName("titulo-principal");
        mainPanel.add(titulo);
        
        // 1. VerticalPanel
        HTML seccionVertical = new HTML("<h3>1. VerticalPanel</h3>");
        mainPanel.add(seccionVertical);
        
        VerticalPanel verticalPanel = new VerticalPanel();
        verticalPanel.setSpacing(5);
        verticalPanel.addStyleName("panel-ejemplo");
        verticalPanel.add(new Button("Botón 1"));
        verticalPanel.add(new Button("Botón 2"));
        verticalPanel.add(new Button("Botón 3"));
        mainPanel.add(verticalPanel);
        
        // 2. HorizontalPanel
        HTML seccionHorizontal = new HTML("<h3>2. HorizontalPanel</h3>");
        mainPanel.add(seccionHorizontal);
        
        HorizontalPanel horizontalPanel = new HorizontalPanel();
        horizontalPanel.setSpacing(10);
        horizontalPanel.addStyleName("panel-ejemplo");
        horizontalPanel.add(new Button("Izquierda"));
        horizontalPanel.add(new Button("Centro"));
        horizontalPanel.add(new Button("Derecha"));
        mainPanel.add(horizontalPanel);
        
        // 3. FlowPanel
        HTML seccionFlow = new HTML("<h3>3. FlowPanel</h3>");
        mainPanel.add(seccionFlow);
        
        FlowPanel flowPanel = new FlowPanel();
        flowPanel.addStyleName("panel-ejemplo");
        flowPanel.add(new Label("Este es un FlowPanel que permite"));
        flowPanel.add(new Label("que los elementos fluyan naturalmente."));
        flowPanel.add(new Button("Botón en FlowPanel"));
        mainPanel.add(flowPanel);
        
        // 4. DockPanel
        HTML seccionDock = new HTML("<h3>4. DockPanel</h3>");
        mainPanel.add(seccionDock);
        
        DockPanel dockPanel = new DockPanel();
        dockPanel.setSize("400px", "200px");
        dockPanel.addStyleName("panel-ejemplo");
        dockPanel.add(new Label("Norte"), DockPanel.NORTH);
        dockPanel.add(new Label("Sur"), DockPanel.SOUTH);
        dockPanel.add(new Label("Este"), DockPanel.EAST);
        dockPanel.add(new Label("Oeste"), DockPanel.WEST);
        dockPanel.add(new Label("Centro"), DockPanel.CENTER);
        mainPanel.add(dockPanel);
        
        // 5. Panel anidado (combinación)
        HTML seccionAnidado = new HTML("<h3>5. Paneles Anidados</h3>");
        mainPanel.add(seccionAnidado);
        
        HorizontalPanel panelAnidado = new HorizontalPanel();
        panelAnidado.setSpacing(10);
        panelAnidado.addStyleName("panel-ejemplo");
        
        VerticalPanel columna1 = new VerticalPanel();
        columna1.add(new Label("Columna 1"));
        columna1.add(new Button("Botón A"));
        columna1.add(new Button("Botón B"));
        
        VerticalPanel columna2 = new VerticalPanel();
        columna2.add(new Label("Columna 2"));
        columna2.add(new Button("Botón C"));
        columna2.add(new Button("Botón D"));
        
        panelAnidado.add(columna1);
        panelAnidado.add(columna2);
        mainPanel.add(panelAnidado);
        
        RootPanel.get("root").add(mainPanel);
    }
}

