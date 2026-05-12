package com.example.persistencia;

import com.example.modelos.Mantenimiento;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MantenimientoDAO {
    private Connection conexion;

    public MantenimientoDAO(Connection conexion) {
        this.conexion = conexion;
    }
    public boolean crearMantenimiento(Mantenimiento Mantenimiento){
        String sql = "INSERT INTO mantenimientos (marca, tipo_mantenimiento, descripcion) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)){
            stmt.setString(1, Mantenimiento.getMarca());
            stmt.setString(2, Mantenimiento.getTipoMantenimiento());
            stmt.setString(3, Mantenimiento.getDescripcion());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }
    public List<Mantenimiento> obtenerTodos() {
        List<Mantenimiento> lista = new ArrayList<>();
        String sql = "SELECT id, marca, tipo_mantenimiento, descripcion FROM mantenimientos";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Mantenimiento(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("tipo_mantenimiento"),
                        rs.getString("descripcion")));
            }
        } catch (SQLException e) {
            System.err.println("✗ Error al consultar: " + e.getMessage());
        }
        return lista;
    }

    public Mantenimiento obtenerPorId(int id){
        String sql = "SELECT id, marca, tipo_mantenimiento, descripcion FROM mantenimientos WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)){
            stmt.setInt(1,id);
            try (ResultSet rs = stmt.executeQuery()){
                if (rs.next()){
                    return new Mantenimiento(
                            rs.getInt("id"),
                            rs.getString("marca"),
                            rs.getString("tipo_mantenimiento"),
                            rs.getString("descripcion"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener por ID: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizarMantenimiento(Mantenimiento mantenimiento) {
        String sql = "UPDATE mantenimientos SET marca = ?, tipo_mantenimiento = ?, descripcion = ? WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, mantenimiento.getMarca());
            stmt.setString(2, mantenimiento.getTipoMantenimiento());
            stmt.setString(3, mantenimiento.getDescripcion());
            stmt.setInt(4, mantenimiento.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("✗ Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarMantenimiento(int id){
        String sql = "DELETE FROM mantenimientos WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar Mantenimiento: " + e.getMessage());
            return false;
        }
    }

}
