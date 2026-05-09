package clases;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO {

    public List<Departamento> listar() {
        List<Departamento> lista = new ArrayList<>();

        String sql = "SELECT idDepartamento, departamento FROM departamento ORDER BY departamento";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Departamento departamento = new Departamento();
                departamento.setIdDepartamento(rs.getString("idDepartamento"));
                departamento.setDepartamento(rs.getString("departamento"));
                lista.add(departamento);
            }

        } catch (Exception e) {
            System.out.println("Error al listar departamentos: " + e.getMessage());
        }

        return lista;
    }
}
