package Casa.NG.Interfaz;

import Casa.NG.Negocio.Pedido;
import Casa.NG.Negocio.Producto;

// Main.java
public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("P01", "Mouse", 25.0);
        Producto p2 = new Producto("P02", "Teclado", 45.0);
        Producto p3 = new Producto("P03", "Audífonos", 60.0);
        Producto p4 = new Producto("P04", "Monitor", 180.0);

        Pedido pedido = new Pedido();
        pedido.agregarProducto(p1, 2);
        pedido.agregarProducto(p2, 1);
        pedido.agregarProducto(p3, 1);
        pedido.agregarProducto(p4, 1);
        pedido.agregarProducto(p1, 3); // Desafío: acumula Mouse a x5

        System.out.println(pedido.mostrarResumen());
        System.out.println("Cantidad de detalles: " + pedido.cantidadDetalles());
        System.out.println("Eliminar índice 1 (válido): " + pedido.eliminarDetalle(1));
        System.out.println("Eliminar índice 10 (inválido): " + pedido.eliminarDetalle(10));
        System.out.println("\n" + pedido.mostrarResumen());
    }
}