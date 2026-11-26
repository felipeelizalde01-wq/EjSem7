package Casa.NG.Negocio;

// DetallePedido.java
public class DetallePedido {
    private Producto producto;
    private int cantidad;

    public DetallePedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }

    public void agregarCantidad(int extra) {
        if (extra > 0) {
            this.cantidad += extra;
        }
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public String mostrarInformacion() {
        return producto.getNombre() + " x" + cantidad + " ($" + producto.getPrecio()
                + " c/u) = $" + calcularSubtotal();
    }
}