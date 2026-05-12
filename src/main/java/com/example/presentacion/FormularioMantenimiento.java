package com.example.presentacion;

import com.example.negocio.MantenimientoService;
import com.example.modelos.Mantenimiento;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class FormularioMantenimiento extends JPanel {

    private JTextField txtMarca;
    private JComboBox<String> cmbTipo;
    private JTextArea txtDescripcion;
    private JTable tablaResultados;
    private DefaultTableModel modeloTabla;
    private JLabel lblEstado;

    private JButton btnGuardar;
    private JButton btnCancelar;
    private TitledBorder borderFormulario;

    private MantenimientoService servicio;
    private boolean modoEdicion = false;
    private int idEditando = -1;

    public FormularioMantenimiento() {
        this.servicio = new MantenimientoService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        crearComponentes();
        cargarDatos();
    }

    private void crearComponentes() {
        lblEstado = new JLabel("Listo para usar");
        lblEstado.setForeground(new Color(0, 100, 0));
        lblEstado.setFont(new Font("Arial", Font.BOLD, 12));

        add(crearPanelFormulario(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        borderFormulario = BorderFactory.createTitledBorder("Formulario de Mantenimiento");
        panel.setBorder(borderFormulario);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Marca
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Marca:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txtMarca = new JTextField(20);
        txtMarca.setToolTipText("Ej: Dell, HP, Lenovo");
        panel.add(txtMarca, gbc);
        gbc.weightx = 0;

        // Tipo
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        cmbTipo = new JComboBox<>(new String[]{"Preventivo", "Correctivo", "Limpieza", "Actualización"});
        cmbTipo.setToolTipText("Selecciona el tipo de mantenimiento");
        panel.add(cmbTipo, gbc);
        gbc.weightx = 0;

        // Descripción
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setToolTipText("Describe el problema o el trabajo realizado");
        panel.add(new JScrollPane(txtDescripcion), gbc);
        gbc.weightx = 0;

        // Botones
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(34, 139, 34));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.addActionListener(this::guardarOActualizar);
        panelBotones.add(btnGuardar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(100, 100, 100));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panelBotones.add(btnLimpiar);

        btnCancelar = new JButton("Cancelar edición");
        btnCancelar.setBackground(new Color(200, 100, 0));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setVisible(false);
        btnCancelar.addActionListener(e -> desactivarModoEdicion());
        panelBotones.add(btnCancelar);

        JButton btnActualizar = new JButton("Actualizar Tabla");
        btnActualizar.setBackground(new Color(0, 102, 204));
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.addActionListener(e -> cargarDatos());
        panelBotones.add(btnActualizar);

        panel.add(panelBotones, gbc);
        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Mantenimientos Registrados"));

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Marca", "Tipo", "Descripción"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tablaResultados = new JTable(modeloTabla);
        tablaResultados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaResultados.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablaResultados.getColumnModel().getColumn(1).setPreferredWidth(100);
        tablaResultados.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaResultados.getColumnModel().getColumn(3).setPreferredWidth(400);
        panel.add(new JScrollPane(tablaResultados), BorderLayout.CENTER);

        JPanel panelBotonesTabla = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnEditar = new JButton("Editar Seleccionado");
        btnEditar.setBackground(new Color(204, 140, 0));
        btnEditar.setForeground(Color.WHITE);
        btnEditar.addActionListener(this::editarSeleccionado);
        panelBotonesTabla.add(btnEditar);

        JButton btnEliminar = new JButton("Eliminar Seleccionado");
        btnEliminar.setBackground(new Color(178, 34, 34));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.addActionListener(this::eliminarSeleccionado);
        panelBotonesTabla.add(btnEliminar);

        panel.add(panelBotonesTabla, BorderLayout.SOUTH);
        return panel;
    }

    // Carga los datos del registro seleccionado en el formulario
    private void editarSeleccionado(ActionEvent e) {
        int fila = tablaResultados.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un registro para editar", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        idEditando = (int) modeloTabla.getValueAt(fila, 0);
        String marca = (String) modeloTabla.getValueAt(fila, 1);
        String tipo  = (String) modeloTabla.getValueAt(fila, 2);
        String desc  = (String) modeloTabla.getValueAt(fila, 3);

        txtMarca.setText(marca);
        cmbTipo.setSelectedItem(tipo);
        txtDescripcion.setText(desc);

        activarModoEdicion();
        txtMarca.requestFocus();
    }

    private void activarModoEdicion() {
        modoEdicion = true;
        borderFormulario.setTitle("Editando registro ID: " + idEditando);
        btnGuardar.setText("Actualizar");
        btnGuardar.setBackground(new Color(204, 140, 0));
        btnCancelar.setVisible(true);
        lblEstado.setText("Modo edición — ID: " + idEditando);
        lblEstado.setForeground(new Color(150, 80, 0));
        repaint();
    }

    private void desactivarModoEdicion() {
        modoEdicion = false;
        idEditando = -1;
        borderFormulario.setTitle("Formulario de Mantenimiento");
        btnGuardar.setText("Guardar");
        btnGuardar.setBackground(new Color(34, 139, 34));
        btnCancelar.setVisible(false);
        limpiarFormulario();
        lblEstado.setText("Listo para usar");
        lblEstado.setForeground(new Color(0, 100, 0));
        repaint();
    }

    // Un solo método para Guardar o Actualizar según el modo
    private void guardarOActualizar(ActionEvent e) {
        String marca = txtMarca.getText().trim();
        String tipo  = (String) cmbTipo.getSelectedItem();
        String desc  = txtDescripcion.getText().trim();

        if (marca.isEmpty() || desc.isEmpty()) {
            lblEstado.setText("✗ Por favor completa todos los campos");
            lblEstado.setForeground(new Color(178, 34, 34));
            JOptionPane.showMessageDialog(this, "Por favor completa todos los campos", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (modoEdicion) {
            boolean ok = servicio.actualizarMantenimiento(idEditando, marca, tipo, desc);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Registro actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                desactivarModoEdicion();
                cargarDatos();
            } else {
                lblEstado.setText("✗ Error al actualizar");
                lblEstado.setForeground(new Color(178, 34, 34));
                JOptionPane.showMessageDialog(this, "Error al actualizar. Verifica la conexión.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            boolean ok = servicio.guardarMantenimiento(marca, tipo, desc);
            if (ok) {
                lblEstado.setText("✓ Mantenimiento guardado exitosamente");
                lblEstado.setForeground(new Color(0, 100, 0));
                limpiarFormulario();
                cargarDatos();
                JOptionPane.showMessageDialog(this, "Mantenimiento guardado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                lblEstado.setText("✗ Error al guardar mantenimiento");
                lblEstado.setForeground(new Color(178, 34, 34));
                JOptionPane.showMessageDialog(this, "Error al guardar. Verifica la conexión a la BD.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarDatos() {
        modeloTabla.setRowCount(0);
        List<Mantenimiento> lista = servicio.obtenerTodos();
        for (Mantenimiento m : lista) {
            modeloTabla.addRow(new Object[]{m.getId(), m.getMarca(), m.getTipoMantenimiento(), m.getDescripcion()});
        }
        lblEstado.setText("Tabla actualizada: " + lista.size() + " registros");
        lblEstado.setForeground(new Color(0, 0, 100));
    }

    private void eliminarSeleccionado(ActionEvent e) {
        int fila = tablaResultados.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para eliminar", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        int opcion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este registro?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            if (servicio.eliminarMantenimiento(id)) {
                if (modoEdicion && id == idEditando) desactivarModoEdicion();
                JOptionPane.showMessageDialog(this, "Registro eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarDatos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiarFormulario() {
        txtMarca.setText("");
        cmbTipo.setSelectedIndex(0);
        txtDescripcion.setText("");
        txtMarca.requestFocus();
    }
}
