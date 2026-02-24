package gestionAulas;
public class Reserva {
    private Usuario usuario;
    private Puesto puesto;
    private String franjaHoraria;

    public Reserva(Usuario usuario, Puesto puesto, String franjaHoraria) {
        this.usuario = usuario;
        this.puesto = puesto;
        this.franjaHoraria = franjaHoraria;
    }

    @Override
    public String toString() {
        return "Reserva: " + usuario.getNombre() + " - Puesto " + puesto.getNumero() + " (" + franjaHoraria + ")";
    }
}