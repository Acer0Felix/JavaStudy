/**
 * Ejemplo 10: Spring Boot Completo
 * Aplicación completa con múltiples características
 */
package com.ejemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Ejemplo10_SpringBootCompleto {
    public static void main(String[] args) {
        SpringApplication.run(Ejemplo10_SpringBootCompleto.class, args);
    }
}

@Controller
@RequestMapping("/productos")
class ProductoController {
    
    private List<Producto> productos = new ArrayList<>();
    
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productos);
        model.addAttribute("titulo", "Lista de Productos");
        return "productos/lista";
    }
    
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "productos/form";
    }
    
    @PostMapping
    public String crear(@ModelAttribute Producto producto) {
        producto.setId(System.currentTimeMillis());
        productos.add(producto);
        return "redirect:/productos";
    }
    
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        Optional<Producto> producto = productos.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst();
        
        if (producto.isPresent()) {
            model.addAttribute("producto", producto.get());
            return "productos/form";
        }
        return "redirect:/productos";
    }
    
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Producto producto) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId().equals(id)) {
                producto.setId(id);
                productos.set(i, producto);
                break;
            }
        }
        return "redirect:/productos";
    }
    
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        productos.removeIf(p -> p.getId().equals(id));
        return "redirect:/productos";
    }
}

class Producto {
    private Long id;
    private String nombre;
    private Double precio;
    private Integer stock;
    
    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}


