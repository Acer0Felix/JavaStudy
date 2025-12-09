/**
 * Ejemplo 6: Operadores Bitwise
 * Operaciones a nivel de bits
 */
public class Ejemplo06_OperadoresBitwise {
    public static void main(String[] args) {
        int a = 5;  // 0101 en binario
        int b = 3;  // 0011 en binario
        
        System.out.println("a = " + a + " (binario: 0101)");
        System.out.println("b = " + b + " (binario: 0011)\n");
        
        // AND bitwise
        System.out.println("a & b (AND): " + (a & b) + " (binario: 0001)");
        
        // OR bitwise
        System.out.println("a | b (OR): " + (a | b) + " (binario: 0111)");
        
        // XOR bitwise
        System.out.println("a ^ b (XOR): " + (a ^ b) + " (binario: 0110)");
        
        // NOT bitwise
        System.out.println("~a (NOT): " + (~a) + " (complemento)");
        
        // Desplazamiento a la izquierda
        System.out.println("a << 1 (desplazamiento izquierda): " + (a << 1) + " (binario: 1010)");
        
        // Desplazamiento a la derecha
        System.out.println("a >> 1 (desplazamiento derecha): " + (a >> 1) + " (binario: 0010)");
        
        // Desplazamiento a la derecha sin signo
        System.out.println("a >>> 1 (desplazamiento derecha sin signo): " + (a >>> 1));
    }
}


