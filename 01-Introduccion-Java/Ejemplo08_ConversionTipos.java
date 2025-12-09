/**
 * Ejemplo 8: Conversión de Tipos
 * Muestra conversión implícita y explícita (casting)
 */
public class Ejemplo08_ConversionTipos {
    public static void main(String[] args) {
        // Conversión implícita (automática)
        int numeroInt = 100;
        long numeroLong = numeroInt; // int se convierte a long automáticamente
        double numeroDouble = numeroInt; // int se convierte a double
        
        System.out.println("int: " + numeroInt);
        System.out.println("long: " + numeroLong);
        System.out.println("double: " + numeroDouble);
        
        // Conversión explícita (casting)
        double decimal = 9.78;
        int entero = (int) decimal; // Se pierde la parte decimal
        System.out.println("\ndouble: " + decimal);
        System.out.println("int (después de casting): " + entero);
        
        // Conversión de String a número
        String textoNumero = "123";
        int numeroDesdeTexto = Integer.parseInt(textoNumero);
        double decimalDesdeTexto = Double.parseDouble("45.67");
        
        System.out.println("\nString: " + textoNumero);
        System.out.println("int desde String: " + numeroDesdeTexto);
        System.out.println("double desde String: " + decimalDesdeTexto);
        
        // Conversión de número a String
        int numero = 456;
        String texto = String.valueOf(numero);
        String texto2 = Integer.toString(numero);
        
        System.out.println("\nint: " + numero);
        System.out.println("String: " + texto);
    }
}


