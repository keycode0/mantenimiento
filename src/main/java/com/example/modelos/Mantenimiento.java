package com.example.modelos;

public class Mantenimiento {

    private int id;
    private String marca;
    private String tipoMantenimiento;
    private String descripcion;


    public Mantenimiento(String marca, String tipoMantenimiento, String descripcion) {
        this.marca = marca;
        this.tipoMantenimiento = tipoMantenimiento;
        this.descripcion = descripcion;
    }

    public Mantenimiento(int id, String marca, String tipoMantenimiento, String descripcion) {
        this.id = id;
        this.marca = marca;
        this.tipoMantenimiento = tipoMantenimiento;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipoMantenimiento() {
        return tipoMantenimiento;
    }

    public void setTipoMantenimiento(String tipoMantenimiento) {
        this.tipoMantenimiento = tipoMantenimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        return "Mantenimiento{id=" + id + ", marca='" + marca + "', tipo='" + tipoMantenimiento + "', descripcion='"
                + descripcion + "'}";
    }
}
