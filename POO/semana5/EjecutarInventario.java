public class EjecutarInventario {
    private static class Producto {
        private final String codigo;
        private final String nombre;
        private final double precio;
        private int stock;

        public Producto(String codigo, String nombre, double precio, int stock) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.precio = precio;
            this.stock = stock;
        }

        public void calcularInventario() {
            System.out.println("Valor del inventario: " + (precio * stock));
        }

        public void agregarStock(int unidades) {
            stock += unidades;
        }

        public void venderUnidades(int unidades) {
            if (unidades <= stock) {
                stock -= unidades;
            } else {
                System.out.println("Stock insuficiente");
            }
        }

        @Override
        public String toString() {
            return codigo + " - " + nombre + " - " + precio + " - " + stock;
        }
    }

    public static void main (String[] args) {
        // Crear un objeto de la clase Producto
        Producto producto1 = new Producto("P001", "Laptop", 1500.0, 10);
        
        // Mostrar la información del producto
        System.out.println(producto1.toString());


        Producto producto2 = new Producto("P002", "Smartphone", 800.0, 20);
        System.out.println(producto2.toString());

        producto1.calcularInventario();
        producto1.agregarStock(5);
        System.out.println(producto1.toString());

        producto1.venderUnidades(3);
        System.out.println(producto1.toString());

        producto1.venderUnidades(100);
        System.out.println(producto1.toString());
    } 
    
}
