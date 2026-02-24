package gestionAulas;
import java.util.ArrayList;

public class GestorPrestamos {
    private ArrayList<Prestamo> prestamosActivos = new ArrayList<>();

    public void registrarPrestamo(Prestamo p) {
        prestamosActivos.add(p);
    }

    public void revisarSanciones() {
        System.out.println("\n--- CONTROL DE SANCIONES ---");
        for (Prestamo p : prestamosActivos) {
            if (p.estaFueraDePlazo()) {
                System.out.println("ALERTA: Sanción para " + p.getUsuario().getNombre() + " por retraso.");
            }
        }
    }
}