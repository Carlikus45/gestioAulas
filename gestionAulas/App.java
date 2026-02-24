package gestionAulas;
public class App {
    public static void main(String[] args) {
        // Inicialización de Gestores
        GestorUsuario gU = new GestorUsuario();
        GestorReservas gR = new GestorReservas();
        GestorPrestamos gP = new GestorPrestamos();

        // 1. Crear Usuarios
        Alumno a1 = new Alumno("101", "Pepe", "pepe@escuela.com", "1º DAW");
        Profesor p1 = new Profesor("201", "Ana", "ana@escuela.com", "Sistemas");
        gU.darAlta(a1);
        gU.darAlta(p1);

        // 2. Gestionar Puestos
        Aula aulaInformatica = new Aula("Aula 1", 10);
        Puesto puestoLibre = aulaInformatica.getPuestos().get(0);
        gR.crearReserva(a1, puestoLibre, "08:00 - 10:00");

        // 3. Gestionar Préstamos
        Portatil laptop = new Portatil("L01", "Lenovo ThinkPad");
        // Simulamos un préstamo caducado (-5 días) para ver la sanción
        Prestamo pres1 = new Prestamo(a1, laptop, -5);
        gP.registrarPrestamo(pres1);

        // Resultados
        gU.listarUsuarios();
        gR.mostrarReservas();
        gP.revisarSanciones();
    }
}