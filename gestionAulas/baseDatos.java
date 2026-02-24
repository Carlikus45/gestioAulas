package gestionAulas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class baseDatos {
    public static void main(String[] args) {
        
        String nombreBD = "gestionAulas"; 
        String usuario = "root";                        
        String password = "1234";                           
        

        String url = "jdbc:mysql://localhost:3306/" + nombreBD;

        System.out.println("Iniciando conexión...");

        try {

            Connection conexion = DriverManager.getConnection(url, usuario, password);
            
            if (conexion != null) {
                System.out.println("✅ ¡CONECTADO EXITOSAMENTE A: " + nombreBD + "!");
                
                
                conexion.close(); 
            }

        } catch (SQLException e) {
            System.out.println("❌ ERROR DE CONEXIÓN:");
            System.out.println(e.getMessage()); 
        }
    }
}

