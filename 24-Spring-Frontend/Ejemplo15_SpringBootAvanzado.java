/**
 * Ejemplo 15: Spring Boot Avanzado
 * Aplicación completa con todas las características
 */
package com.ejemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class Ejemplo15_SpringBootAvanzado {
    public static void main(String[] args) {
        SpringApplication.run(Ejemplo15_SpringBootAvanzado.class, args);
    }
    
    // Configurar CORS
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:3000")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedHeaders("*");
            }
        };
    }
}

// Controller principal
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "index";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}

// REST API Controller
package com.ejemplo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1")
public class ApiController {
    
    private Map<Long, Map<String, Object>> datos = new HashMap<>();
    
    @GetMapping("/items")
    public List<Map<String, Object>> listar() {
        return new ArrayList<>(datos.values());
    }
    
    @GetMapping("/items/{id}")
    public ResponseEntity<Map<String, Object>> obtener(@PathVariable Long id) {
        Map<String, Object> item = datos.get(id);
        if (item != null) {
            return ResponseEntity.ok(item);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/items")
    public ResponseEntity<Map<String, Object>> crear(@RequestBody Map<String, Object> item) {
        Long id = System.currentTimeMillis();
        item.put("id", id);
        item.put("fechaCreacion", new Date());
        datos.put(id, item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }
    
    @PutMapping("/items/{id}")
    public ResponseEntity<Map<String, Object>> actualizar(@PathVariable Long id, 
                                                          @RequestBody Map<String, Object> item) {
        if (datos.containsKey(id)) {
            item.put("id", id);
            item.put("fechaActualizacion", new Date());
            datos.put(id, item);
            return ResponseEntity.ok(item);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (datos.remove(id) != null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}


