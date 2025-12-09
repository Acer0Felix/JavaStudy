/**
 * Ejemplo 11: Métodos de String
 * Muestra algunos métodos útiles de la clase String
 */
public class Ejemplo11_StringMethods {
    public static void main(String[] args) {
        String texto = "  Hola Mundo Java  ";
        
        // Longitud de la cadena
        System.out.println("Longitud: " + texto.length());
        
        // Convertir a mayúsculas
        System.out.println("Mayúsculas: " + texto.toUpperCase());
        
        // Convertir a minúsculas
        System.out.println("Minúsculas: " + texto.toLowerCase());
        
        // Eliminar espacios al inicio y final
        System.out.println("Sin espacios: '" + texto.trim() + "'");
        
        // Obtener un carácter en una posición
        System.out.println("Carácter en posición 5: " + texto.charAt(5));
        
        // Subcadena
        System.out.println("Subcadena (0-4): " + texto.substring(0, 4));
        
        // Reemplazar caracteres
        System.out.println("Reemplazar 'a' por 'o': " + texto.replace('a', 'o'));
        
        // Verificar si contiene una subcadena
        System.out.println("¿Contiene 'Mundo'? " + texto.contains("Mundo"));
        
        // Dividir en un array
        String[] palabras = "Java es genial".split(" ");
        System.out.println("Palabras separadas:");
        for (String palabra : palabras) {
            System.out.println("  - " + palabra);
        }
    }
}


