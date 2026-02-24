package gestionAulas;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Inicialización de los gestores (Controladores)
        GestorUsuario gestorU = new GestorUsuario();
        GestorReservas gestorR = new GestorReservas();
        GestorPrestamos gestorP = new GestorPrestamos();
        
        Aula aulaInformatica = new Aula("Aula 101", 5);
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        System.out.println("SISTEMA DE GESTIÓN DE AULAS - 1º DAW");

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Gestión de Usuarios (Alta)");
            System.out.println("2. Reserva de Puestos");
            System.out.println("3. Préstamo de Equipos");
            System.out.println("4. Ver Sanciones y Retrasos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();
                        System.out.print("¿Es Alumno (A) o Profesor (P)?: ");
                        String tipo = sc.nextLine();
                        
                        if (tipo.equalsIgnoreCase("A")) {
                            gestorU.darAlta(new Alumno("ALU-" + nom.hashCode(), nom, nom + "@edu.es", "1º DAW"));
                        } else {
                            gestorU.darAlta(new Profesor("PRO-" + nom.hashCode(), nom, nom + "@edu.es", "Informática"));
                        }
                        break;

                    case 2:
                        System.out.println("Estado del " + aulaInformatica.getNombre() + ":");
                        for (Puesto p : aulaInformatica.getPuestos()) {
                            String estado = p.isOcupado() ? "[OCUPADO]" : "[LIBRE]";
                            System.out.println("Puesto " + p.getNumero() + ": " + estado);
                        }
                        System.out.print("Número de puesto a reservar: ");
                        int numP = Integer.parseInt(sc.nextLine());
                        gestorR.crearReserva(new Alumno("1", "Usuario Prueba", "test@test.com", "DAW"), 
                                           aulaInformatica.getPuestos().get(numP - 1), "09:00 - 11:00");
                        break;

                    case 3:
                        System.out.println("Registrando préstamo de Portátil...");
                        Portatil laptop = new Portatil("LP-99", "Dell Latitude");
                        gestorP.registrarPrestamo(new Prestamo(new Alumno("1", "User", "u@u.com", "1"), laptop, 7));
                        System.out.println("✔ Equipo prestado correctamente.");
                        break;

                    case 4:
                        gestorP.revisarSanciones();
                        break;

                    case 5:
                        System.out.println("Cerrando sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error: Introduce un dato válido.");
            }

        } while (opcion != 5);

        sc.close();
    }
}