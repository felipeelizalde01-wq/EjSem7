package Casa.NG.Negocio;

// Pedido.java
import java.util.ArrayList;

public class Pedido {
    private ArrayList<DetallePedido> detalles;

    public Pedido() {
        this.detalles = new ArrayList<>();
    }

    // Composición + Desafío: acumular si el producto ya existe
    public void agregarProducto(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            return;
        }
        for (DetallePedido d : detalles) {
            if (d.getProducto().getCodigo().equals(producto.getCodigo())) {
                d.agregarCantidad(cantidad);
                return;
            }
        }
        detalles.add(new DetallePedido(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido d : detalles) {
            total += d.calcularSubtotal();
        }
        return total;
    }

    public int cantidadDetalles() {
        return detalles.size();
    }

    public boolean eliminarDetalle(int posicion) {
        if (posicion >= 0 && posicion < detalles.size()) {
            detalles.remove(posicion);
            return true;
        }
        return false;
    }

    public String mostrarResumen() {
        if (detalles.isEmpty()) {
            return "El pedido no tiene detalles.";
        }
        String resumen = "=== RESUMEN DEL PEDIDO ===\n";
        for (int i = 0; i < detalles.size(); i++) {
            resumen += i + ". " + detalles.get(i).mostrarInformacion() + "\n";
        }
        resumen += "TOTAL: $" + calcularTotal();
        return resumen;
    }
}