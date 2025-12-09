/**
 * Ejemplo 10: Polimorfismo Avanzado
 * Ejemplo completo con múltiples clases
 */
abstract class Forma {
    abstract double calcularArea();
    abstract void dibujar();
}

class Circulo extends Forma {
    double radio;
    
    Circulo(double radio) {
        this.radio = radio;
    }
    
    @Override
    double calcularArea() {
        return Math.PI * radio * radio;
    }
    
    @Override
    void dibujar() {
        System.out.println("○ Círculo (radio=" + radio + ")");
    }
}

class Rectangulo extends Forma {
    double ancho, alto;
    
    Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    
    @Override
    double calcularArea() {
        return ancho * alto;
    }
    
    @Override
    void dibujar() {
        System.out.println("▭ Rectángulo (" + ancho + "x" + alto + ")");
    }
}

public class Ejemplo10_PolimorfismoAvanzado {
    static void procesarForma(Forma forma) {
        forma.dibujar();
        System.out.println("Área: " + forma.calcularArea());
        System.out.println();
    }
    
    public static void main(String[] args) {
        Forma[] formas = {
            new Circulo(5.0),
            new Rectangulo(4.0, 6.0),
            new Circulo(3.0)
        };
        
        double areaTotal = 0;
        for (Forma forma : formas) {
            procesarForma(forma);
            areaTotal += forma.calcularArea();
        }
        
        System.out.println("Área total: " + areaTotal);
    }
}


