/**
 * Ejemplo 4: PathVariable
 * Variables en la ruta URL
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Ejemplo04_PathVariable {
    
    // Variable simple en la ruta
    @GetMapping("/usuario/{id}")
    @ResponseBody
    public String obtenerUsuario(@PathVariable Long id) {
        return "Usuario con ID: " + id;
    }
    
    // Múltiples variables
    @GetMapping("/usuario/{id}/perfil/{seccion}")
    @ResponseBody
    public String perfil(@PathVariable Long id, 
                        @PathVariable String seccion) {
        return "Usuario " + id + " - Sección: " + seccion;
    }
    
    // Variable con expresión regular
    @GetMapping("/articulo/{id:[0-9]+}")
    @ResponseBody
    public String articulo(@PathVariable Long id) {
        return "Artículo ID: " + id;
    }
    
    // Variable opcional
    @GetMapping({"/categoria/{categoria}", "/categoria"})
    @ResponseBody
    public String categoria(@PathVariable(required = false) String categoria) {
        if (categoria != null) {
            return "Categoría: " + categoria;
        }
        return "Todas las categorías";
    }
}


