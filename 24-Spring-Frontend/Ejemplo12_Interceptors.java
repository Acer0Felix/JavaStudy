/**
 * Ejemplo 12: Interceptors
 * Interceptar requests y responses
 */
package com.ejemplo.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class Ejemplo12_Interceptors implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, 
                           HttpServletResponse response, 
                           Object handler) throws Exception {
        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);
        
        // Ejemplo: verificar autenticación
        String usuario = (String) request.getSession().getAttribute("usuario");
        if (usuario == null && !request.getRequestURI().equals("/login")) {
            response.sendRedirect("/login");
            return false; // Detener el procesamiento
        }
        
        return true; // Continuar
    }
    
    @Override
    public void postHandle(HttpServletRequest request, 
                          HttpServletResponse response, 
                          Object handler, 
                          ModelAndView modelAndView) throws Exception {
        // Agregar atributos comunes a todas las vistas
        if (modelAndView != null) {
            modelAndView.addObject("version", "1.0.0");
            modelAndView.addObject("año", java.util.Calendar.getInstance().get(java.util.Calendar.YEAR));
        }
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, 
                               HttpServletResponse response, 
                               Object handler, 
                               Exception ex) throws Exception {
        long startTime = (Long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        long executeTime = endTime - startTime;
        
        System.out.println("Request procesado en: " + executeTime + "ms");
        
        if (ex != null) {
            System.err.println("Error en request: " + ex.getMessage());
        }
    }
}

// Configuración del interceptor
package com.ejemplo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Autowired
    private Ejemplo12_Interceptors interceptors;
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(interceptors)
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/public/**");
    }
}


