package gestionAulas;
public abstract class Equipo {
    protected String idEquipo;
    protected String modelo;

    public Equipo(String idEquipo, String modelo) {
        this.idEquipo = idEquipo;
        this.modelo = modelo;
    }
}