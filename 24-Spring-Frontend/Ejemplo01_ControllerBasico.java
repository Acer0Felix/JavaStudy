/**
 * Ejemplo 1: Controller Básico
 * Controlador Spring MVC simple
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Ejemplo01_ControllerBasico {
    
    @GetMapping("/hola")
    @ResponseBody
    public String hola() {
        return "¡Hola desde Spring MVC!";
    }
    
    @GetMapping("/")
    public String index() {
        return "index"; // Retorna la vista index.html
    }
}


