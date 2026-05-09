
package Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoriDAO {
    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT idCategoria, descripcion FROM categoria ORDER BY descripcion";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categoria departamento = new Categoria();
                departamento.setIdCategoriaString(rs.getString("idCategoria"));
                departamento.setCategoriaString(rs.getString("categoria"));
                lista.add(departamento);
            }

        } catch (Exception e) {
            System.out.println("Error al listar departamentos: " + e.getMessage());
        }

        return lista;
    }
}
