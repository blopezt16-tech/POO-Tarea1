package GettersAndSetters;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);
    }

    public void setPrecio(double precio) {
        if (precio > 0) { this.precio = precio; } 
        else { System.out.println("El precio debe ser mayor a 0."); }
    }

    public void setStock(int stock) {
        if (stock >= 0) { this.stock = stock; } 
        else { System.out.println("El stock no puede ser negativo."); }
    }

    public void vender(int cantidad) {
        if (cantidad > 0 && this.stock >= cantidad) {
            this.stock -= cantidad;
            System.out.println("Venta exitosa. Nuevo stock: " + this.stock);
        } else {
            System.out.println("No hay suficiente stock para vender " + cantidad + " unidades.");
        }
    }
    
  
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
}  