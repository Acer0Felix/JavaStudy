/**
 * Ejemplo 2: RequestMapping
 * Mapeo de URLs y métodos HTTP
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/usuarios")
public class Ejemplo02_RequestMapping {
    
    // GET /usuarios
    @RequestMapping(method = RequestMethod.GET)
    @ResponseBody
    public String listar() {
        return "Lista de usuarios";
    }
    
    // GET /usuarios/{id}
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    @ResponseBody
    public String obtener(Long id) {
        return "Usuario con ID: " + id;
    }
    
    // POST /usuarios
    @RequestMapping(method = RequestMethod.POST)
    @ResponseBody
    public String crear(String nombre) {
        return "Usuario creado: " + nombre;
    }
    
    // PUT /usuarios/{id}
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    @ResponseBody
    public String actualizar(Long id, String nombre) {
        return "Usuario " + id + " actualizado: " + nombre;
    }
    
    // DELETE /usuarios/{id}
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    @ResponseBody
    public String eliminar(Long id) {
        return "Usuario " + id + " eliminado";
    }
}


