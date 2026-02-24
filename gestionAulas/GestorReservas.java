package gestionAulas;
import java.util.ArrayList;

public class GestorReservas {
    private ArrayList<Reserva> reservas = new ArrayList<>();

    public void crearReserva(Usuario u, Puesto p, String hora) {
        if (!p.isOcupado()) {
            p.setOcupado(true);
            reservas.add(new Reserva(u, p, hora));
            System.out.println("Reserva confirmada.");
        } else {
            System.out.println("Puesto no disponible.");
        }
    }

    public void mostrarReservas() {
        for (Reserva r : reservas) System.out.println(r);
    }
}