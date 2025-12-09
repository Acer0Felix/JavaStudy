package com.ejemplo.gwt.client;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.CheckBox;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RadioButton;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Ejemplo 6: CheckBox y RadioButton
 * 
 * Demuestra el uso de:
 * - CheckBox: casillas de verificación (selección múltiple)
 * - RadioButton: botones de radio (selección única dentro de un grupo)
 */
public class Ejemplo06_CheckBoxRadioButton implements EntryPoint {

    @Override
    public void onModuleLoad() {
        VerticalPanel panel = new VerticalPanel();
        panel.setSpacing(20);
        panel.addStyleName("checkbox-radio-panel");
        
        Label titulo = new Label("CheckBox y RadioButton en GWT");
        titulo.addStyleName("titulo");
        panel.add(titulo);
        
        // Sección de CheckBox
        HTML seccionCheckBox = new HTML("<h3>CheckBox (Selección Múltiple)</h3>");
        panel.add(seccionCheckBox);
        
        Label labelIntereses = new Label("Selecciona tus intereses:");
        panel.add(labelIntereses);
        
        CheckBox checkBox1 = new CheckBox("Programación");
        CheckBox checkBox2 = new CheckBox("Diseño");
        CheckBox checkBox3 = new CheckBox("Música");
        CheckBox checkBox4 = new CheckBox("Deportes");
        CheckBox checkBox5 = new CheckBox("Lectura");
        
        panel.add(checkBox1);
        panel.add(checkBox2);
        panel.add(checkBox3);
        panel.add(checkBox4);
        panel.add(checkBox5);
        
        Label resultadoCheckBox = new Label();
        resultadoCheckBox.addStyleName("resultado");
        
        Button botonMostrarCheckBox = new Button("Mostrar seleccionados");
        botonMostrarCheckBox.addClickHandler(event -> {
            StringBuilder seleccionados = new StringBuilder("Intereses seleccionados: ");
            boolean algunoSeleccionado = false;
            
            if (checkBox1.getValue()) {
                seleccionados.append("Programación");
                algunoSeleccionado = true;
            }
            if (checkBox2.getValue()) {
                if (algunoSeleccionado) seleccionados.append(", ");
                seleccionados.append("Diseño");
                algunoSeleccionado = true;
            }
            if (checkBox3.getValue()) {
                if (algunoSeleccionado) seleccionados.append(", ");
                seleccionados.append("Música");
                algunoSeleccionado = true;
            }
            if (checkBox4.getValue()) {
                if (algunoSeleccionado) seleccionados.append(", ");
                seleccionados.append("Deportes");
                algunoSeleccionado = true;
            }
            if (checkBox5.getValue()) {
                if (algunoSeleccionado) seleccionados.append(", ");
                seleccionados.append("Lectura");
                algunoSeleccionado = true;
            }
            
            if (!algunoSeleccionado) {
                resultadoCheckBox.setText("No hay intereses seleccionados");
            } else {
                resultadoCheckBox.setText(seleccionados.toString());
            }
        });
        
        panel.add(botonMostrarCheckBox);
        panel.add(resultadoCheckBox);
        
        // Sección de RadioButton
        HTML seccionRadioButton = new HTML("<h3>RadioButton (Selección Única)</h3>");
        panel.add(seccionRadioButton);
        
        Label labelNivel = new Label("Selecciona tu nivel de experiencia:");
        panel.add(labelNivel);
        
        // Todos los RadioButton deben tener el mismo nombre para formar un grupo
        String grupoNivel = "nivelExperiencia";
        RadioButton radioPrincipiante = new RadioButton(grupoNivel, "Principiante");
        RadioButton radioIntermedio = new RadioButton(grupoNivel, "Intermedio");
        RadioButton radioAvanzado = new RadioButton(grupoNivel, "Avanzado");
        RadioButton radioExperto = new RadioButton(grupoNivel, "Experto");
        
        // Seleccionar uno por defecto
        radioIntermedio.setValue(true);
        
        panel.add(radioPrincipiante);
        panel.add(radioIntermedio);
        panel.add(radioAvanzado);
        panel.add(radioExperto);
        
        Label resultadoRadio = new Label();
        resultadoRadio.addStyleName("resultado");
        
        // Manejador para cada RadioButton
        radioPrincipiante.addValueChangeHandler(event -> {
            if (event.getValue()) {
                resultadoRadio.setText("Nivel seleccionado: Principiante");
            }
        });
        
        radioIntermedio.addValueChangeHandler(event -> {
            if (event.getValue()) {
                resultadoRadio.setText("Nivel seleccionado: Intermedio");
            }
        });
        
        radioAvanzado.addValueChangeHandler(event -> {
            if (event.getValue()) {
                resultadoRadio.setText("Nivel seleccionado: Avanzado");
            }
        });
        
        radioExperto.addValueChangeHandler(event -> {
            if (event.getValue()) {
                resultadoRadio.setText("Nivel seleccionado: Experto");
            }
        });
        
        panel.add(resultadoRadio);
        
        // Múltiples grupos de RadioButton
        HTML seccionMultiplesGrupos = new HTML("<h3>Múltiples Grupos de RadioButton</h3>");
        panel.add(seccionMultiplesGrupos);
        
        Label labelColor = new Label("Color favorito:");
        String grupoColor = "colorFavorito";
        RadioButton radioRojo = new RadioButton(grupoColor, "Rojo");
        RadioButton radioVerde = new RadioButton(grupoColor, "Verde");
        RadioButton radioAzul = new RadioButton(grupoColor, "Azul");
        
        panel.add(labelColor);
        panel.add(radioRojo);
        panel.add(radioVerde);
        panel.add(radioAzul);
        
        Label resultadoColor = new Label();
        resultadoColor.addStyleName("resultado");
        
        Button botonMostrarColor = new Button("Mostrar color seleccionado");
        botonMostrarColor.addClickHandler(event -> {
            if (radioRojo.getValue()) {
                resultadoColor.setText("Color seleccionado: Rojo");
            } else if (radioVerde.getValue()) {
                resultadoColor.setText("Color seleccionado: Verde");
            } else if (radioAzul.getValue()) {
                resultadoColor.setText("Color seleccionado: Azul");
            } else {
                resultadoColor.setText("No hay color seleccionado");
            }
        });
        
        panel.add(botonMostrarColor);
        panel.add(resultadoColor);
        
        RootPanel.get("root").add(panel);
    }
}

