package clases;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ClienteDAO {
    
    //insertar dato
    public boolean agregar(Cliente cliente) {
        String sql = "INSERT INTO cliente(dui, nombres, apellidos, fechaNacimiento, celular, idDepartamento) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getDui());
            ps.setString(2, cliente.getNombres());
            ps.setString(3, cliente.getApellidos());
            ps.setString(4, cliente.getFechaNacimiento());
            ps.setString(5, cliente.getCelular());
            ps.setString(6, cliente.getIdDepartamento());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al agregar: " + e.getMessage());
            return false;
        }
    }

    // leer paquete de datos
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cliente cliente = new Cliente( 
                    rs.getString("dui"),
                    rs.getString("nombres"),
                    rs.getString("apellidos"),
                    rs.getString("fechaNacimiento"),
                    rs.getString("celular"),
                    rs.getString("idDepartamento")
                );
                lista.add(cliente);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al listar: " + e.getMessage());
        }
        return lista;
    }

    //actualizar
    public boolean actualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nombres=?, apellidos=?, fechaNacimiento=?, celular=?, idDepartamento=? WHERE dui=?";
        try (Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getFechaNacimiento());
            ps.setString(4, cliente.getCelular());   
            ps.setString(5, cliente.getDui());
            ps.setString(6, cliente.getIdDepartamento());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // eliminar dato
    public boolean eliminar(String dui) {
        String sql = "DELETE FROM cliente WHERE dui=?";
        try (Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dui);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al eliminar: " + e.getMessage());
            return false;
        }
    }
    
    
    public Cliente obtenerClientePorDui(String dui) {
        Cliente cliente = null;
        String sql = "SELECT * FROM cliente WHERE dui = ?";
        try (Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dui);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setDui(rs.getString("dui"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApellidos(rs.getString("apellidos"));
                cliente.setFechaNacimiento(rs.getString("fechaNacimiento"));
                cliente.setCelular(rs.getString("celular"));
                cliente.setIdDepartamento(rs.getString("idDepartamento"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return cliente;
    }
     
}
