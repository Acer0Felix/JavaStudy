/**
 * Ejemplo 6: Formularios
 * Procesar formularios HTML
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Ejemplo06_Formularios {
    
    // Mostrar formulario
    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("titulo", "Formulario de Usuario");
        return "formulario";
    }
    
    // Procesar formulario POST
    @PostMapping("/formulario")
    public String procesarFormulario(@RequestParam String nombre,
                                    @RequestParam String email,
                                    @RequestParam Integer edad,
                                    Model model) {
        model.addAttribute("mensaje", "Usuario registrado exitosamente");
        model.addAttribute("nombre", nombre);
        model.addAttribute("email", email);
        model.addAttribute("edad", edad);
        return "resultado";
    }
    
    // Formulario con objeto
    @GetMapping("/usuario/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario-form";
    }
    
    @PostMapping("/usuario/guardar")
    public String guardarUsuario(Usuario usuario, Model model) {
        // Aquí guardarías el usuario en la base de datos
        model.addAttribute("mensaje", "Usuario guardado: " + usuario.getNombre());
        return "resultado";
    }
    
    // Clase interna para ejemplo
    public static class Usuario {
        private String nombre;
        private String email;
        private Integer edad;
        
        // Getters y setters
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public Integer getEdad() { return edad; }
        public void setEdad(Integer edad) { this.edad = edad; }
    }
}


