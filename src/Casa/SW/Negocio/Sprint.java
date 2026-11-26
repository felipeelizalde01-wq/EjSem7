package Casa.SW.Negocio;

// Sprint.java
import java.util.ArrayList;

public class Sprint {
    private ArrayList<Tarea> tareas;

    public Sprint() {
        this.tareas = new ArrayList<>();
    }

    // Composición + Desafío: impedir códigos duplicados
    public boolean crearTarea(String codigo, String titulo, double horas) {
        if (buscarTarea(codigo) != null) {
            return false;
        }
        tareas.add(new Tarea(codigo, titulo, horas));
        return true;
    }

    public Tarea buscarTarea(String codigo) {
        for (Tarea t : tareas) {
            if (t.getCodigo().equals(codigo)) {
                return t;
            }
        }
        return null;
    }

    public boolean completarTarea(String codigo) {
        Tarea t = buscarTarea(codigo);
        if (t != null) {
            t.marcarCompletada();
            return true;
        }
        return false;
    }

    public int contarCompletadas() {
        int contador = 0;
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularHorasPendientes() {
        double total = 0;
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                total += t.getHoras();
            }
        }
        return total;
    }

    public String mostrarTareas() {
        if (tareas.isEmpty()) {
            return "No hay tareas en el sprint.";
        }
        String resultado = "";
        for (Tarea t : tareas) {
            resultado += t.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}