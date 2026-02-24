package gestionAulas;
import java.time.LocalDate;

public class Prestamo {
    private Usuario usuario;
    private Equipo equipo;
    private LocalDate fechaVencimiento;

    public Prestamo(Usuario u, Equipo e, int dias) {
        this.usuario = u;
        this.equipo = e;
        this.fechaVencimiento = LocalDate.now().plusDays(dias);
    }

    public boolean estaFueraDePlazo() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    public Usuario getUsuario() { return usuario; }
}