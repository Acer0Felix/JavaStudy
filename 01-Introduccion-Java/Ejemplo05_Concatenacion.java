/**
 * Ejemplo 5: Concatenación de Strings
 * Muestra diferentes formas de concatenar cadenas
 */
public class Ejemplo05_Concatenacion {
    public static void main(String[] args) {
        String nombre = "María";
        String apellido = "García";
        int edad = 28;
        
        // Concatenación con el operador +
        String nombreCompleto = nombre + " " + apellido;
        System.out.println("Nombre completo: " + nombreCompleto);
        
        // Concatenación con números
        String mensaje = nombre + " tiene " + edad + " años";
        System.out.println(mensaje);
        
        // Concatenación múltiple
        String info = "Estudiante: " + nombre + " " + apellido + 
                     ", Edad: " + edad + " años";
        System.out.println(info);
        
        // Usando concat() método
        String saludo = "Hola, ".concat(nombre);
        System.out.println(saludo);
    }
}


