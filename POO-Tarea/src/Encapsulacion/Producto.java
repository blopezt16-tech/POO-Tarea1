package Encapsulacion;


public class Producto {

    private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            System.out.println("Porcentaje de descuento inválido para " + nombre);
            return;
        }
        double descuento = precio * (porcentaje / 100);
        precio = precio - descuento;
    }

    public void mostrar() {
        System.out.printf("Producto [%s] %s -> Precio actual: $%.2f%n", codigo, nombre, precio);
    }

    public double getPrecio() { return precio; }
}
