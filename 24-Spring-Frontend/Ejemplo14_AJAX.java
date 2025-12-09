/**
 * Ejemplo 14: AJAX con Spring
 * Respuestas JSON para AJAX
 */
package com.ejemplo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class Ejemplo14_AJAX {
    
    // Endpoint que retorna JSON
    @GetMapping("/api/buscar")
    @ResponseBody
    public Map<String, Object> buscar(@RequestParam String query) {
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("query", query);
        resultado.put("resultados", java.util.Arrays.asList("Resultado 1", "Resultado 2"));
        resultado.put("total", 2);
        return resultado;
    }
    
    // Endpoint con ResponseEntity
    @PostMapping("/api/guardar")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> guardar(@RequestBody Map<String, String> datos) {
        Map<String, Object> respuesta = new HashMap<>();
        
        // Validación
        if (datos.get("nombre") == null || datos.get("nombre").isEmpty()) {
            respuesta.put("exito", false);
            respuesta.put("mensaje", "El nombre es obligatorio");
            return ResponseEntity.badRequest().body(respuesta);
        }
        
        // Procesar datos
        respuesta.put("exito", true);
        respuesta.put("mensaje", "Datos guardados exitosamente");
        respuesta.put("id", System.currentTimeMillis());
        
        return ResponseEntity.ok(respuesta);
    }
    
    // Endpoint para autocompletado
    @GetMapping("/api/autocompletar")
    @ResponseBody
    public Map<String, Object> autocompletar(@RequestParam String term) {
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("sugerencias", java.util.Arrays.asList(
            term + " 1", term + " 2", term + " 3"
        ));
        return resultado;
    }
}


