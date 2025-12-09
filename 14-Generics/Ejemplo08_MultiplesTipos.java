/**
 * Ejemplo 8: Múltiples Tipos Genéricos
 * Clases con varios parámetros de tipo
 */
class Par<K, V> {
    private K clave;
    private V valor;
    
    Par(K clave, V valor) {
        this.clave = clave;
        this.valor = valor;
    }
    
    K getClave() {
        return clave;
    }
    
    V getValor() {
        return valor;
    }
    
    void setClave(K clave) {
        this.clave = clave;
    }
    
    void setValor(V valor) {
        this.valor = valor;
    }
    
    @Override
    public String toString() {
        return "Par{clave=" + clave + ", valor=" + valor + "}";
    }
}

public class Ejemplo08_MultiplesTipos {
    public static void main(String[] args) {
        Par<String, Integer> par1 = new Par<>("Edad", 25);
        System.out.println(par1);
        
        Par<Integer, String> par2 = new Par<>(1, "Uno");
        System.out.println(par2);
        
        Par<String, String> par3 = new Par<>("Nombre", "Juan");
        System.out.println(par3);
    }
}


