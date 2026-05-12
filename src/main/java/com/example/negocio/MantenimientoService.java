package com.example.negocio;

import com.example.modelos.Mantenimiento;
import com.example.persistencia.*;
import com.example.persistencia.MantenimientoDAO;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MantenimientoService {

    private MantenimientoDAO dao;

    public MantenimientoService() {
        try {
            Connection conexion = ConexionBD.getInstance().getConexion();
            this.dao = new MantenimientoDAO(conexion);
        } catch (SQLException e) {
            System.err.println("✗ Error al inicializar servicio: " + e.getMessage());
        }
    }

    public boolean guardarMantenimiento(String marca, String tipoMantenimiento, String descripcion) {
        if (dao == null) {
            System.err.println("✗ Sin conexión a la base de datos");
            return false;
        }
        if (marca == null || marca.trim().isEmpty()) {
            System.err.println("✗ Validación: Marca no puede estar vacía");
            return false;
        }
        if (tipoMantenimiento == null || tipoMantenimiento.trim().isEmpty()) {
            System.err.println("✗ Validación: Tipo de mantenimiento no puede estar vacío");
            return false;
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            System.err.println("✗ Validación: Descripción no puede estar vacía");
            return false;
        }
        if (marca.length() > 50) {
            System.err.println("✗ Validación: Marca muy larga (máximo 50 caracteres)");
            return false;
        }
        if (descripcion.length() > 500) {
            System.err.println("✗ Validación: Descripción muy larga (máximo 500 caracteres)");
            return false;
        }
        if (!esTipoValido(tipoMantenimiento)) {
            System.err.println("✗ Validación: Tipo de mantenimiento no válido");
            return false;
        }

        Mantenimiento mant = new Mantenimiento(marca, tipoMantenimiento, descripcion);
        boolean resultado = dao.crearMantenimiento(mant);

        if (resultado) {
            System.out.println("✓ Mantenimiento guardado exitosamente");
        } else {
            System.err.println("✗ Error al guardar mantenimiento en BD");
        }
        return resultado;
    }

    public List<Mantenimiento> obtenerTodos() {
        if (dao == null) return new ArrayList<>();
        return dao.obtenerTodos();
    }

    public Mantenimiento obtenerMantenimiento(int id) {
        if (dao == null) return null;
        return dao.obtenerPorId(id);
    }

    public boolean actualizarMantenimiento(int id, String marca, String tipoMantenimiento, String descripcion) {
        if (dao == null) return false;
        if (marca == null || marca.trim().isEmpty() ||
                tipoMantenimiento == null || tipoMantenimiento.trim().isEmpty() ||
                descripcion == null || descripcion.trim().isEmpty()) {
            System.err.println("✗ Validación: Campos incompletos");
            return false;
        }
        if (!esTipoValido(tipoMantenimiento)) {
            System.err.println("✗ Validación: Tipo de mantenimiento no válido");
            return false;
        }
        return dao.actualizarMantenimiento(new Mantenimiento(id, marca, tipoMantenimiento, descripcion));
    }

    public boolean eliminarMantenimiento(int id) {
        if (dao == null) return false;
        return dao.eliminarMantenimiento(id);
    }

    private boolean esTipoValido(String tipo) {
        return tipo.equals("Preventivo") ||
                tipo.equals("Correctivo") ||
                tipo.equals("Limpieza") ||
                tipo.equals("Actualización");
    }
}
