package gestionAulas;
public class Profesor extends Usuario {
    private String departamento;

    public Profesor(String id, String nombre, String email, String departamento) {
        super(id, nombre, email);
        this.departamento = departamento;
    }
}