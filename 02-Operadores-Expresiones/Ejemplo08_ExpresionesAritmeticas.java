/**
 * Ejemplo 8: Expresiones Aritméticas
 * Combinación de operadores en expresiones complejas
 */
public class Ejemplo08_ExpresionesAritmeticas {
    public static void main(String[] args) {
        // Calcular el área de un círculo
        double radio = 5.0;
        double area = Math.PI * radio * radio;
        System.out.println("Área del círculo (radio=" + radio + "): " + area);
        
        // Calcular el promedio
        int nota1 = 85, nota2 = 90, nota3 = 78;
        double promedio = (nota1 + nota2 + nota3) / 3.0;
        System.out.println("Promedio de notas: " + promedio);
        
        // Ecuación cuadrática: ax² + bx + c
        int a = 2, b = 5, c = 3;
        int x = 2;
        int resultado = a * x * x + b * x + c;
        System.out.println("2x² + 5x + 3 donde x=" + x + ": " + resultado);
        
        // Conversión de temperatura
        double celsius = 25.0;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
        
        // Calcular porcentaje
        double total = 200.0;
        double parte = 45.0;
        double porcentaje = (parte / total) * 100.0;
        System.out.println(parte + " de " + total + " = " + porcentaje + "%");
    }
}


