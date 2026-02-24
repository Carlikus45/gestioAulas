package gestionAulas;
public class Puesto {
    private int numero;
    private boolean ocupado;

    public Puesto(int numero) {
        this.numero = numero;
        this.ocupado = false;
    }

    public int getNumero() { return numero; }
    public boolean isOcupado() { return ocupado; }
    public void setOcupado(boolean estado) { this.ocupado = estado; }
}
