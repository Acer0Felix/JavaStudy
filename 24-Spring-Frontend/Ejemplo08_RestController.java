/**
 * Ejemplo 8: REST Controller
 * API REST con Spring
 */
package com.ejemplo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class Ejemplo08_RestController {
    
    private List<Usuario> usuarios = new ArrayList<>();
    
    // GET /api/usuarios
    @GetMapping
    public List<Usuario> listar() {
        return usuarios;
    }
    
    // GET /api/usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarios.stream()
            .filter(u -> u.getId().equals(id))
            .findFirst();
        
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    // POST /api/usuarios
    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
        usuario.setId(System.currentTimeMillis());
        usuarios.add(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }
    
    // PUT /api/usuarios/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, 
                                             @RequestBody Usuario usuarioActualizado) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId().equals(id)) {
                usuarioActualizado.setId(id);
                usuarios.set(i, usuarioActualizado);
                return ResponseEntity.ok(usuarioActualizado);
            }
        }
        return ResponseEntity.notFound().build();
    }
    
    // DELETE /api/usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = usuarios.removeIf(u -> u.getId().equals(id));
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    // Clase interna
    public static class Usuario {
        private Long id;
        private String nombre;
        private String email;
        
        // Getters y setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}


