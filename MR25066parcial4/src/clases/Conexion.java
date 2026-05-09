package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import org.mariadb.jdbc.Statement;

public class Conexion {

   private static final String URL = "jdbc:mariadb://localhost:3306";
    private static final String URLcompleta = "jdbc:mariadb://localhost:3306/Biblioteca";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";
    private static final String base = "Biblioteca";
    private static Connection conexion = null;

    static {
        // Ejecutamos la lógica de creación al cargar la clase, antes de cualquier otra cosa.
        try {
            Class.forName("org.mariadb.jdbc.Driver");

            // Llama a la lógica de creación/verificación
            crearBaseDeDatos();
            crearTablas();

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: No se encontró el driver de MariaDB.", "Driver Missing", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL durante la inicialización: " + e.getMessage(), "DB Init Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static Connection conectar() throws SQLException {
        // 3. Este método usa la URL COMPLETA
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URLcompleta, USUARIO, PASSWORD);
            JOptionPane.showMessageDialog(null, "Conexión establecida con éxito.", "Conexión", JOptionPane.INFORMATION_MESSAGE);
        }
        return conexion;
    }

    // Método para cerrar la conexión
    public static void desconectar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                JOptionPane.showMessageDialog(null, "? Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "? Error al cerrar la conexión: " + e.getMessage());
        }
    }

    public static void crearBaseDeDatos() throws SQLException {
        String sqlCrearDB = "CREATE DATABASE IF NOT EXISTS " + base;
        boolean b = false;
        // Conexión al servidor (URL_BASE) para crear la DB
        try (Connection con = DriverManager.getConnection(URL, USUARIO, PASSWORD); Statement stmt = (Statement) con.createStatement()) {

            stmt.executeUpdate(sqlCrearDB);
            System.out.println("DB '" + base + "' verificada/creada con éxito.");
            b = true;
        }
        if (b == true) {
            crearTablas();
        }

    }

    private static void crearTablas() throws SQLException {
        String sqlCrearLibro = "CREATE TABLE IF NOT EXISTS libro ("
                               + "isbn VARCHAR(17) PRIMARY KEY,"
                               + "titulo VARCHAR(100) NOT NULL,"
                               + "editorial int(2) ZEROFILL NOT NULL,"
                               + "anio CHAR(4) NOT NULL," 
                               + "Ejemplare VARCHAR(15)"
                               + ") ENGINE=InnoDb";
        
        // 5. Usar URL_COMPLETA para conectarse a la DB recién creada y ejecutar DDL
        try (Connection conDB = DriverManager.getConnection(URLcompleta, USUARIO, PASSWORD);
             Statement stmt = (Statement) conDB.createStatement()) {

            stmt.executeUpdate(sqlCrearLibro);
            System.out.println("Tabla 'libro' verificada/creada con éxito.");
        }
    }
}
