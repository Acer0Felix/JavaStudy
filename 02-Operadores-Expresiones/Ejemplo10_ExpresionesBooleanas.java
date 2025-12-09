/**
 * Ejemplo 10: Expresiones Booleanas
 * Combinación de operadores lógicos y relacionales
 */
public class Ejemplo10_ExpresionesBooleanas {
    public static void main(String[] args) {
        int edad = 25;
        boolean tieneLicencia = true;
        boolean tieneSeguro = false;
        
        // Expresión booleana simple
        boolean puedeConducir = edad >= 18 && tieneLicencia;
        System.out.println("¿Puede conducir? " + puedeConducir);
        
        // Expresión booleana compleja
        boolean puedeRentar = (edad >= 21) && (tieneLicencia || tieneSeguro);
        System.out.println("¿Puede rentar? " + puedeRentar);
        
        // Validación de rango
        int nota = 85;
        boolean notaValida = nota >= 0 && nota <= 100;
        System.out.println("¿Nota válida (0-100)? " + notaValida);
        
        // Múltiples condiciones
        int temperatura = 22;
        boolean climaAgradable = temperatura > 20 && temperatura < 30;
        System.out.println("¿Clima agradable (20-30°C)? " + climaAgradable);
        
        // Negación de expresiones
        boolean noEsFinDeSemana = !(true); // simplificado
        System.out.println("¿No es fin de semana? " + noEsFinDeSemana);
        
        // Expresión con OR
        char letra = 'a';
        boolean esVocal = letra == 'a' || letra == 'e' || letra == 'i' || 
                         letra == 'o' || letra == 'u';
        System.out.println("¿'" + letra + "' es vocal? " + esVocal);
    }
}


