package com.ejemplo;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

@ManagedBean
@SessionScoped
public class UsuarioBean {
    private String nombre;
    private String mensaje;
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getMensaje() {
        return mensaje;
    }
    
    public String saludar() {
        mensaje = "Hola, " + nombre + "!";
        return "exito";
    }
}


