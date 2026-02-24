package gestionAulas;
import java.util.ArrayList;

public class Aula {
    private String nombre;
    private ArrayList<Puesto> puestos;

    public Aula(String nombre, int capacidad) {
        this.nombre = nombre;
        this.puestos = new ArrayList<>();
        for (int i = 1; i <= capacidad; i++) {
            puestos.add(new Puesto(i));
        }
    }

    public String getNombre() { return nombre; }
    public ArrayList<Puesto> getPuestos() { return puestos; }
}
