/**
 * Ejemplo 3: Múltiples bloques catch
 * Capturar diferentes tipos de excepciones
 */
public class Ejemplo03_MultiplesCatch {
    public static void procesar(String[] args) {
        try {
            int indice = Integer.parseInt(args[0]);
            int[] numeros = {10, 20, 30};
            int resultado = 100 / numeros[indice];
            System.out.println("Resultado: " + resultado);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de rango");
        } catch (NumberFormatException e) {
            System.out.println("Error: Formato de número inválido");
        } catch (ArithmeticException e) {
            System.out.println("Error: División por cero");
        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        procesar(new String[]{"0"}); // Funciona
        procesar(new String[]{"10"}); // ArrayIndexOutOfBoundsException
        procesar(new String[]{"abc"}); // NumberFormatException
    }
}


