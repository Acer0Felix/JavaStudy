/**
 * Ejemplo 13: Manejo de Excepciones
 * Manejar excepciones globalmente
 */
package com.ejemplo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class Ejemplo13_ExceptionHandler {
    
    // Manejar excepción específica
    @ExceptionHandler(UsuarioNoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String usuarioNoEncontrado(UsuarioNoEncontradoException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        model.addAttribute("codigo", 404);
        return "error/usuario-no-encontrado";
    }
    
    // Manejar excepción genérica
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String errorGeneral(Exception ex, Model model) {
        model.addAttribute("error", "Ha ocurrido un error");
        model.addAttribute("mensaje", ex.getMessage());
        model.addAttribute("codigo", 500);
        return "error/general";
    }
    
    // Manejar errores de validación
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String argumentoInvalido(IllegalArgumentException ex, Model model) {
        model.addAttribute("error", "Parámetro inválido");
        model.addAttribute("mensaje", ex.getMessage());
        return "error/validacion";
    }
}

// Excepción personalizada
class UsuarioNoEncontradoException extends RuntimeException {
    public UsuarioNoEncontradoException(Long id) {
        super("Usuario con ID " + id + " no encontrado");
    }
}


