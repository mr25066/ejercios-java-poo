
package Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductoDAO {
    public boolean agregar(Producto producto) {
        String sql = "INSERT INTO producto(idProducto, nombre, descripcion, precio, idCategoria) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, producto.getIdprocducto());
            ps.setString(2, producto.getNombre());
            ps.setString(3, producto.getDescripccion());
            ps.setString(4, producto.getPrecio());
            ps.setString(5, producto.getCategoria());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al agregar: " + e.getMessage());
            return false;
        }
    }

    
    
    
    
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.idProducto,p.nombre,p.descripcion,p.precio,p.idCategoria " + "FROM producto p  " + "INNER JOIN categrioa c " + "ON p.idCategoria = c.idCategoria ";
        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                Producto producto =new Producto(
                    rs.getString("id"),
                    rs.getString("nombres"),
                    rs.getString("descripcion"),
                    rs.getString("precio"),
                    rs.getString("idcategoria")
                );
                lista.add(producto);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }
}
