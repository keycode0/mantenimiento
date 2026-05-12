package com.example.presentacion;

import javax.swing.*;

public class VentanaPrincipal extends JFrame{

    public VentanaPrincipal() {
        setTitle("Sistema de Mantenimiento de Computadoras");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        add(new FormularioMantenimiento());
    }
}
