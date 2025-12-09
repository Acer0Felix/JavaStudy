/**
 * Ejemplo 9: Validación
 * Validar datos de entrada
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;
import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Controller
public class Ejemplo09_Validacion {
    
    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new UsuarioForm());
        return "registro";
    }
    
    @PostMapping("/registro")
    public String procesarRegistro(@Valid UsuarioForm usuario, 
                                   BindingResult result, 
                                   Model model) {
        if (result.hasErrors()) {
            return "registro";
        }
        
        model.addAttribute("mensaje", "Usuario registrado exitosamente");
        return "exito";
    }
    
    // Clase de formulario con validaciones
    public static class UsuarioForm {
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
        private String nombre;
        
        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no es válido")
        private String email;
        
        @Min(value = 18, message = "Debe ser mayor de 18 años")
        private Integer edad;
        
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        private String password;
        
        // Getters y setters
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public Integer getEdad() { return edad; }
        public void setEdad(Integer edad) { this.edad = edad; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}


