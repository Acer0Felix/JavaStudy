/**
 * Ejemplo 8: Condiciones Anidadas
 * if-else dentro de otros if-else
 */
public class Ejemplo08_CondicionesAnidadas {
    public static void main(String[] args) {
        int edad = 25;
        boolean tieneLicencia = true;
        boolean tieneSeguro = true;
        
        // Condiciones anidadas
        if (edad >= 18) {
            System.out.println("Es mayor de edad");
            if (tieneLicencia) {
                System.out.println("Tiene licencia de conducir");
                if (tieneSeguro) {
                    System.out.println("Puede conducir legalmente");
                } else {
                    System.out.println("Necesita seguro para conducir");
                }
            } else {
                System.out.println("Necesita licencia para conducir");
            }
        } else {
            System.out.println("Es menor de edad");
        }
        
        // Validación de usuario y contraseña
        String usuario = "admin";
        String password = "1234";
        
        if (usuario.equals("admin")) {
            if (password.equals("1234")) {
                System.out.println("\nAcceso concedido");
            } else {
                System.out.println("\nContraseña incorrecta");
            }
        } else {
            System.out.println("\nUsuario no encontrado");
        }
        
        // Sistema de calificaciones
        int nota = 85;
        boolean asistencia = true;
        
        if (nota >= 70) {
            if (asistencia) {
                System.out.println("\nAprobado con buena asistencia");
            } else {
                System.out.println("\nAprobado pero con asistencia deficiente");
            }
        } else {
            System.out.println("\nReprobado");
        }
    }
}


