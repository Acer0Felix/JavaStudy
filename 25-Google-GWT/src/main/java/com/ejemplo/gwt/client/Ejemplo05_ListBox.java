package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.ListBox;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 5: ListBox y Widgets de Selección
 * 
 * Demuestra el uso de ListBox (lista desplegable) y cómo
 * manejar la selección de opciones.
 */
public class Ejemplo05_ListBox implements EntryPoint {

    @Override
    public void onModuleLoad() {
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(15);
        panel.addStyleName("listbox-panel");
        
        Label titulo = new Label("Ejemplo de ListBox");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // ListBox simple (lista desplegable)
        Label labelPais = new Label("Selecciona un país:");
        ListBox listBoxPais = new ListBox();
        listBoxPais.addItem("Selecciona...", "");
        listBoxPais.addItem("España", "ES");
        listBoxPais.addItem("México", "MX");
        listBoxPais.addItem("Argentina", "AR");
        listBoxPais.addItem("Colombia", "CO");
        listBoxPais.addItem("Chile", "CL");
        
        Label resultadoPais = new Label();
        resultadoPais.addStyleName("resultado");
        
        // Manejador de cambio de selección
        listBoxPais.addChangeHandler(event -> {
            int selectedIndex = listBoxPais.getSelectedIndex();
            if (selectedIndex > 0) {
                String pais = listBoxPais.getItemText(selectedIndex);
                String codigo = listBoxPais.getValue(selectedIndex);
                resultadoPais.setText("País seleccionado: " + pais + " (Código: " + codigo + ")");
            } else {
                resultadoPais.setText("");
            }
        });
        
        panel.add(labelPais);
        panel.add(listBoxPais);
        panel.add(resultadoPais);
        
        // ListBox múltiple (selección múltiple)
        Label labelLenguajes = new Label("Selecciona tus lenguajes de programación (Ctrl+Click para múltiple):");
        ListBox listBoxLenguajes = new ListBox();
        listBoxLenguajes.setMultipleSelect(true);
        listBoxLenguajes.setVisibleItemCount(5);
        listBoxLenguajes.addItem("Java");
        listBoxLenguajes.addItem("Python");
        listBoxLenguajes.addItem("JavaScript");
        listBoxLenguajes.addItem("C++");
        listBoxLenguajes.addItem("C#");
        listBoxLenguajes.addItem("Go");
        listBoxLenguajes.addItem("Rust");
        
        Label resultadoLenguajes = new Label();
        resultadoLenguajes.addStyleName("resultado");
        
        Button botonMostrar = new Button("Mostrar seleccionados");
        botonMostrar.addClickHandler(event -> {
            StringBuilder seleccionados = new StringBuilder("Lenguajes seleccionados: ");
            boolean algunoSeleccionado = false;
            
            for (int i = 0; i < listBoxLenguajes.getItemCount(); i++) {
                if (listBoxLenguajes.isItemSelected(i)) {
                    if (algunoSeleccionado) {
                        seleccionados.append(", ");
                    }
                    seleccionados.append(listBoxLenguajes.getItemText(i));
                    algunoSeleccionado = true;
                }
            }
            
            if (algunoSeleccionado) {
                resultadoLenguajes.setText(seleccionados.toString());
            } else {
                resultadoLenguajes.setText("No hay lenguajes seleccionados");
            }
        });
        
        panel.add(labelLenguajes);
        panel.add(listBoxLenguajes);
        panel.add(botonMostrar);
        panel.add(resultadoLenguajes);
        
        // ListBox dinámico (agregar/eliminar elementos)
        Label labelDinamico = new Label("ListBox dinámico:");
        ListBox listBoxDinamico = new ListBox();
        listBoxDinamico.addItem("Elemento 1");
        listBoxDinamico.addItem("Elemento 2");
        listBoxDinamico.addItem("Elemento 3");
        
        Button botonAgregar = new Button("Agregar elemento");
        Button botonEliminar = new Button("Eliminar seleccionado");
        
        botonAgregar.addClickHandler(event -> {
            int nuevoNumero = listBoxDinamico.getItemCount() + 1;
            listBoxDinamico.addItem("Elemento " + nuevoNumero);
        });
        
        botonEliminar.addClickHandler(event -> {
            int selectedIndex = listBoxDinamico.getSelectedIndex();
            if (selectedIndex >= 0) {
                listBoxDinamico.removeItem(selectedIndex);
            }
        });
        
        panel.add(labelDinamico);
        panel.add(listBoxDinamico);
        panel.add(botonAgregar);
        panel.add(botonEliminar);
        
        RootPanel.get("root").add(panel);
    }
}

