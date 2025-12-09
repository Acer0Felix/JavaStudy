/**
 * Ejemplo 10: Control de Flujo Complejo
 * Combinación de todas las estructuras de control
 */
public class Ejemplo10_ControlFlujoComplejo {
    public static void main(String[] args) {
        // Simulación de sistema de calificaciones
        int[] notas = {85, 92, 78, 65, 88, 95, 72};
        String[] estudiantes = {"Ana", "Luis", "María", "Pedro", "Sofía", "Carlos", "Laura"};
        
        System.out.println("=== Sistema de Calificaciones ===\n");
        
        for (int i = 0; i < notas.length; i++) {
            String nombre = estudiantes[i];
            int nota = notas[i];
            String estado;
            
            // Determinar estado
            if (nota >= 90) {
                estado = "Excelente";
            } else if (nota >= 80) {
                estado = "Bueno";
            } else if (nota >= 70) {
                estado = "Regular";
            } else {
                estado = "Necesita mejorar";
            }
            
            // Determinar si aprobó
            boolean aprobado = nota >= 70;
            
            System.out.println("Estudiante: " + nombre);
            System.out.println("Nota: " + nota);
            System.out.println("Estado: " + estado);
            System.out.println("Aprobado: " + (aprobado ? "Sí" : "No"));
            
            // Mensaje especial para notas altas
            if (nota >= 95) {
                System.out.println("¡Felicitaciones por tu excelente trabajo!");
            }
            
            System.out.println("---");
        }
        
        // Calcular estadísticas
        int suma = 0;
        int maxNota = notas[0];
        int minNota = notas[0];
        
        for (int nota : notas) {
            suma += nota;
            if (nota > maxNota) maxNota = nota;
            if (nota < minNota) minNota = nota;
        }
        
        double promedio = (double) suma / notas.length;
        
        System.out.println("\n=== Estadísticas ===");
        System.out.println("Promedio: " + String.format("%.2f", promedio));
        System.out.println("Nota máxima: " + maxNota);
        System.out.println("Nota mínima: " + minNota);
    }
}


