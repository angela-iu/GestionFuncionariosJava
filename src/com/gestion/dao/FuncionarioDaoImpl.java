package com.gestion.dao;

import com.gestion.config.Conexion;
import com.gestion.exception.GestionException;
import com.gestion.model.Funcionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDaoImpl implements IFuncionarioDao {

    // Consultas SQL como constantes para que el código sea limpio
    private static final String SQL_SELECT = "SELECT * FROM Funcionario";
    private static final String SQL_INSERT = "INSERT INTO Funcionario (cedula, nombres, apellidos, tipo_documento_id, estado_civil_id, genero, direccion, telefono, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    @Override
    public List<Funcionario> listar() throws GestionException {
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // Uso de try-with-resources para cerrar la conexión automáticamente
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                funcionarios.add(mapResultSetToFuncionario(rs));
            }
        } catch (SQLException e) {
            throw new GestionException("Error al listar funcionarios: " + e.getMessage());
        }
        return funcionarios;
    }

    @Override
    public void crear(Funcionario f) throws GestionException {
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {
            
            stmt.setString(1, f.getCedula());
            stmt.setString(2, f.getNombres());
            stmt.setString(3, f.getApellidos());
            stmt.setInt(4, f.getTipoDocumentoId());
            stmt.setInt(5, f.getEstadoCivilId());
            stmt.setString(6, f.getGenero());
            stmt.setString(7, f.getDireccion());
            stmt.setString(8, f.getTelefono());
            // Converto java.util.Date a java.sql.Date
            stmt.setDate(9, new java.sql.Date(f.getFechaNacimiento().getTime()));

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new GestionException("Error al insertar funcionario: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Funcionario f) throws GestionException {
        
    }

    @Override
    public void eliminar(int id) throws GestionException {
        String sql = "DELETE FROM Funcionario WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new GestionException("Error al eliminar: " + e.getMessage());
        }
    }

    // Método auxiliar para no repetir código al leer datos de la DB
    private Funcionario mapResultSetToFuncionario(ResultSet rs) throws SQLException {
        return new Funcionario(
            rs.getInt("id"),
            rs.getString("cedula"),
            rs.getString("nombres"),
            rs.getString("apellidos"),
            rs.getInt("tipo_documento_id"),
            rs.getInt("estado_civil_id"),
            rs.getString("genero"),
            rs.getString("direccion"),
            rs.getString("telefono"),
            rs.getDate("fecha_nacimiento")
        );
    }
}