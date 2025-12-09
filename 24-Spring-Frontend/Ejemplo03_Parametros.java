/**
 * Ejemplo 3: Parámetros de Request
 * Obtener parámetros de la petición
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Ejemplo03_Parametros {
    
    // Parámetro requerido
    @GetMapping("/saludo")
    @ResponseBody
    public String saludo(@RequestParam String nombre) {
        return "Hola, " + nombre + "!";
    }
    
    // Parámetro opcional con valor por defecto
    @GetMapping("/saludo2")
    @ResponseBody
    public String saludo2(@RequestParam(defaultValue = "Usuario") String nombre,
                         @RequestParam(defaultValue = "español") String idioma) {
        if (idioma.equals("ingles")) {
            return "Hello, " + nombre + "!";
        }
        return "Hola, " + nombre + "!";
    }
    
    // Múltiples parámetros
    @GetMapping("/buscar")
    @ResponseBody
    public String buscar(@RequestParam String query,
                        @RequestParam(required = false) Integer pagina,
                        @RequestParam(required = false) Integer tamaño) {
        int pag = pagina != null ? pagina : 1;
        int tam = tamaño != null ? tamaño : 10;
        return "Buscando: " + query + " (Página: " + pag + ", Tamaño: " + tam + ")";
    }
    
    // Parámetro opcional
    @GetMapping("/usuario")
    @ResponseBody
    public String usuario(@RequestParam(required = false) Long id) {
        if (id != null) {
            return "Usuario ID: " + id;
        }
        return "Todos los usuarios";
    }
}


