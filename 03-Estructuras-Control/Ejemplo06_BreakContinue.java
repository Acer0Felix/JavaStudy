/**
 * Ejemplo 6: break y continue
 * Control del flujo en bucles
 */
public class Ejemplo06_BreakContinue {
    public static void main(String[] args) {
        // Uso de break
        System.out.println("Bucle con break (se detiene en 5):");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break; // Sale del bucle
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Uso de continue
        System.out.println("\nBucle con continue (salta números pares):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // Salta a la siguiente iteración
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Break con etiqueta (label)
        System.out.println("\nBreak con etiqueta (sale del bucle externo):");
        externo: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break externo; // Sale del bucle etiquetado
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
        
        // Continue con etiqueta
        System.out.println("\nContinue con etiqueta:");
        externo: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    continue externo; // Continúa con la siguiente iteración del bucle externo
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}


