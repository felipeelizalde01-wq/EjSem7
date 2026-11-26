package Guiado.SW.Interfaz;

import Guiado.SW.Negocio.Desarrollador;
import Guiado.SW.Negocio.Proyecto;

// Main.java
public class Main {
    public static void main(String[] args) {
        Desarrollador d1 = new Desarrollador("D01", "Ana", "Backend", 20);
        Desarrollador d2 = new Desarrollador("D02", "Luis", "Frontend", 15);
        Desarrollador d3 = new Desarrollador("D03", "Carla", "QA", 25);

        Proyecto proyecto = new Proyecto("Sistema de Ventas");

        // Proyecto inicialmente vacío
        System.out.println(proyecto.mostrarEquipo());

        // Agregar 3 desarrolladores
        proyecto.agregarDesarrollador(d1);
        proyecto.agregarDesarrollador(d2);
        proyecto.agregarDesarrollador(d3);
        System.out.println(proyecto.mostrarEquipo());

        // Buscar existente e inexistente
        Desarrollador b1 = proyecto.buscarDesarrollador("D02");
        System.out.println("Buscar D02: " + (b1 != null ? b1.mostrarInformacion() : "No encontrado"));

        Desarrollador b2 = proyecto.buscarDesarrollador("D99");
        System.out.println("Buscar D99: " + (b2 != null ? b2.mostrarInformacion() : "No encontrado"));

        // Mayor carga y horas totales
        Desarrollador mayor = proyecto.obtenerMayorCarga();
        System.out.println("Mayor carga: " + (mayor != null ? mayor.mostrarInformacion() : "Ninguno"));
        System.out.println("Total horas: " + proyecto.calcularTotalHoras());

        // Eliminar uno
        System.out.println("Eliminar D01: " + proyecto.eliminarDesarrollador("D01"));
        System.out.println("Total horas tras eliminar: " + proyecto.calcularTotalHoras());
        System.out.println("d1 sigue existiendo fuera: " + d1.mostrarInformacion());
    }
}