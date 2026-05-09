package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {
   
    private static final String URL = "jdbc:mariadb://localhost:3306/clinica"; // Cambia el nombre de la BD
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Si tienes contraseña, agrégala aquí
    private static Connection conexion = null;
    
    public static Connection conectar() {
        
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("org.mariadb.jdbc.Driver"); // Carga el driver
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                //JOptionPane.showMessageDialog(null,"? Conexión establecida correctamente.");
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,"No se encontró el driver JDBC de MariaDB");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al conectar: " + e.getMessage());
        }
        return conexion;
    }
    
    public static void desconectar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                JOptionPane.showMessageDialog(null,"? Conexión cerrada.");
            }
        } catch (SQLException e) {
             JOptionPane.showMessageDialog(null,"? Error al cerrar la conexión: " + e.getMessage());
        }
    }

    
}
