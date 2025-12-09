/**
 * Ejemplo 10: Patrón Builder
 * Construir objetos complejos paso a paso
 */
class Pizza {
    private String masa;
    private String salsa;
    private String queso;
    private String topping;
    
    private Pizza(Builder builder) {
        this.masa = builder.masa;
        this.salsa = builder.salsa;
        this.queso = builder.queso;
        this.topping = builder.topping;
    }
    
    @Override
    public String toString() {
        return "Pizza{masa='" + masa + "', salsa='" + salsa + 
               "', queso='" + queso + "', topping='" + topping + "'}";
    }
    
    static class Builder {
        private String masa;
        private String salsa;
        private String queso;
        private String topping;
        
        Builder masa(String masa) {
            this.masa = masa;
            return this;
        }
        
        Builder salsa(String salsa) {
            this.salsa = salsa;
            return this;
        }
        
        Builder queso(String queso) {
            this.queso = queso;
            return this;
        }
        
        Builder topping(String topping) {
            this.topping = topping;
            return this;
        }
        
        Pizza build() {
            return new Pizza(this);
        }
    }
}

public class Ejemplo10_Builder {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder()
            .masa("Delgada")
            .salsa("Tomate")
            .queso("Mozzarella")
            .topping("Pepperoni")
            .build();
        
        System.out.println(pizza);
    }
}


