/**
 * Ejemplo 5: Model y ModelAndView
 * Pasar datos a la vista
 */
package com.ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Ejemplo05_ModelAndView {
    
    // Usando Model
    @GetMapping("/modelo")
    public String conModelo(Model model) {
        model.addAttribute("titulo", "Ejemplo de Model");
        model.addAttribute("mensaje", "Hola desde Spring MVC");
        model.addAttribute("usuario", "Juan");
        return "ejemplo"; // vista: ejemplo.html
    }
    
    // Usando ModelAndView
    @GetMapping("/modelview")
    public ModelAndView conModelAndView() {
        ModelAndView mav = new ModelAndView("ejemplo");
        mav.addObject("titulo", "Ejemplo de ModelAndView");
        mav.addObject("mensaje", "Usando ModelAndView");
        mav.addObject("usuario", "María");
        return mav;
    }
    
    // Múltiples atributos
    @GetMapping("/datos")
    public String datosComplejos(Model model) {
        model.addAttribute("nombre", "Ana");
        model.addAttribute("edad", 25);
        model.addAttribute("ciudad", "Madrid");
        model.addAttribute("activo", true);
        return "datos";
    }
}


