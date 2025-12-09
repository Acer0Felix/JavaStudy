/**
 * Ejemplo 2: Estructura switch
 * Selección múltiple basada en un valor
 */
public class Ejemplo02_Switch {
    public static void main(String[] args) {
        int dia = 3;
        
        // Switch tradicional
        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            default:
                System.out.println("Fin de semana");
        }
        
        // Switch con múltiples casos
        char operacion = '+';
        switch (operacion) {
            case '+':
            case '-':
            case '*':
            case '/':
                System.out.println("Operación aritmética válida");
                break;
            default:
                System.out.println("Operación no válida");
        }
        
        // Switch expression (Java 14+)
        String mes = "Enero";
        int dias = switch (mes) {
            case "Enero", "Marzo", "Mayo", "Julio", "Agosto", "Octubre", "Diciembre" -> 31;
            case "Abril", "Junio", "Septiembre", "Noviembre" -> 30;
            case "Febrero" -> 28;
            default -> 0;
        };
        System.out.println(mes + " tiene " + dias + " días");
    }
}


