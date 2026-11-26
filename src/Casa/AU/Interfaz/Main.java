package Casa.AU.Interfaz;

import Casa.AU.Negocio.Actuador;
import Casa.AU.Negocio.Controlador;

// Main.java
public class Main {
    public static void main(String[] args) {
        Actuador a1 = new Actuador("ACT01", "Neumático", 80.0, true);
        Actuador a2 = new Actuador("ACT02", "Hidráulico", 50.0, true);
        Actuador a3 = new Actuador("ACT03", "Eléctrico", 0.0, false);
        Actuador a4 = new Actuador("ACT04", "Neumático", 90.0, true);
        Actuador a5 = new Actuador("ACT05", "Eléctrico", 30.0, false);

        Controlador controlador = new Controlador();
        controlador.agregarActuador(a1);
        controlador.agregarActuador(a2);
        controlador.agregarActuador(a3);
        controlador.agregarActuador(a4);
        controlador.agregarActuador(a5);

        // Desafío: probar código duplicado
        Actuador duplicado = new Actuador("ACT01", "Otro", 10.0, true);
        System.out.println("Agregar duplicado ACT01: " + controlador.agregarActuador(duplicado));

        System.out.println("Activos: " + controlador.contarActivos());
        System.out.println("Posición promedio: " + controlador.calcularPosicionPromedio() + "%");

        Actuador b1 = controlador.buscarActuador("ACT04");
        System.out.println("Buscar ACT04: " + (b1 != null ? b1.mostrarInformacion() : "No encontrado"));

        System.out.println("Eliminar ACT03: " + controlador.eliminarActuador("ACT03"));
        System.out.println("Nuevo promedio: " + controlador.calcularPosicionPromedio() + "%");
        System.out.println("ACT03 sigue existiendo fuera: " + a3.mostrarInformacion());
    }
}