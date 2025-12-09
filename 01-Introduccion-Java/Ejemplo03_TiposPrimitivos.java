/**
 * Ejemplo 3: Tipos Primitivos
 * Muestra todos los tipos primitivos de Java
 */
public class Ejemplo03_TiposPrimitivos {
    public static void main(String[] args) {
        // Enteros
        byte byteVar = 127;           // -128 a 127
        short shortVar = 32767;       // -32,768 a 32,767
        int intVar = 2147483647;      // -2^31 a 2^31-1
        long longVar = 9223372036854775807L; // -2^63 a 2^63-1
        
        // Decimales
        float floatVar = 3.14f;       // 32 bits
        double doubleVar = 3.141592653589793; // 64 bits
        
        // Carácter
        char charVar = 'A';           // Un solo carácter
        
        // Booleano
        boolean boolVar = true;       // true o false
        
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);
    }
}


