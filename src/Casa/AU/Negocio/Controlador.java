package Casa.AU.Negocio;

// Controlador.java
import java.util.ArrayList;

public class Controlador {
    private ArrayList<Actuador> actuadores;

    public Controlador() {
        this.actuadores = new ArrayList<>();
    }

    // Agregación + Desafío: evitar códigos duplicados
    public boolean agregarActuador(Actuador actuador) {
        if (actuador == null || buscarActuador(actuador.getCodigo()) != null) {
            return false;
        }
        actuadores.add(actuador);
        return true;
    }

    public Actuador buscarActuador(String codigo) {
        for (Actuador a : actuadores) {
            if (a.getCodigo().equals(codigo)) {
                return a;
            }
        }
        return null;
    }

    public boolean eliminarActuador(String codigo) {
        Actuador encontrado = buscarActuador(codigo);
        if (encontrado != null) {
            return actuadores.remove(encontrado);
        }
        return false;
    }

    public int contarActivos() {
        int contador = 0;
        for (Actuador a : actuadores) {
            if (a.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularPosicionPromedio() {
        if (actuadores.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (Actuador a : actuadores) {
            suma += a.getPosicion();
        }
        return suma / actuadores.size();
    }
}