package gestionAulas;
import java.util.ArrayList;

public class GestorUsuario {
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    public void darAlta(Usuario u) {
        usuarios.add(u);
        System.out.println("Usuario registrado: " + u.getNombre());
    }

    public void listarUsuarios() {
        System.out.println("\n--- LISTADO DE USUARIOS ---");
        for (Usuario u : usuarios) System.out.println(u);
    }
}
