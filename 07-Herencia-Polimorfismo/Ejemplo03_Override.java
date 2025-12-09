/**
 * Ejemplo 3: Sobrescritura de Métodos (Override)
 * Redefinir métodos heredados
 */
class Forma {
    void dibujar() {
        System.out.println("Dibujando una forma");
    }
    
    double calcularArea() {
        return 0;
    }
}

class Circulo extends Forma {
    double radio;
    
    Circulo(double radio) {
        this.radio = radio;
    }
    
    @Override
    void dibujar() {
        System.out.println("Dibujando un círculo");
    }
    
    @Override
    double calcularArea() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Forma {
    double ancho, alto;
    
    Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    
    @Override
    void dibujar() {
        System.out.println("Dibujando un rectángulo");
    }
    
    @Override
    double calcularArea() {
        return ancho * alto;
    }
}

public class Ejemplo03_Override {
    public static void main(String[] args) {
        Circulo c = new Circulo(5.0);
        c.dibujar();
        System.out.println("Área: " + c.calcularArea());
        
        Rectangulo r = new Rectangulo(4.0, 6.0);
        r.dibujar();
        System.out.println("Área: " + r.calcularArea());
    }
}


