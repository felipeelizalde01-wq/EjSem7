package Casa.SW.Interfaz;

import Casa.SW.Negocio.Sprint;
import Casa.SW.Negocio.Tarea;

// Main.java
public class Main {
    public static void main(String[] args) {
        Sprint sprint = new Sprint();

        sprint.crearTarea("T01", "Configurar BD", 4.0);
        sprint.crearTarea("T02", "Crear Login", 6.5);
        sprint.crearTarea("T03", "Módulo Ventas", 10.0);
        sprint.crearTarea("T04", "Pruebas QA", 5.0);
        sprint.crearTarea("T05", "Documentación", 3.0);

        // Desafío: probar código duplicado
        System.out.println("Crear duplicada T01: " + sprint.crearTarea("T01", "Repetida", 2.0));

        // Completar tareas
        sprint.completarTarea("T01");
        sprint.completarTarea("T02");

        System.out.println("\n=== TAREAS DEL SPRINT ===");
        System.out.println(sprint.mostrarTareas());
        System.out.println("Completadas: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes: " + sprint.calcularHorasPendientes() + "h");

        Tarea encontrada = sprint.buscarTarea("T03");
        System.out.println("Buscar T03: " + (encontrada != null ? encontrada.mostrarInformacion() : "No encontrada"));
    }
}