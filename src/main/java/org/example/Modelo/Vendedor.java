package org.example.Modelo;

public class Vendedor {
    private Integer id;
    private String nombre;
    private String telefono;
    private String telefono;
    private String correo;
    private Double salarioMensual;
    private Integer numeroVentasalmes;

    public Vendedor() {
    }

    public Vendedor(Integer id, String nombre, String telefono, String telefono1, String correo, Double salarioMensual, Integer numeroVentasalmes) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.telefono = telefono1;
        this.correo = correo;
        this.salarioMensual = salarioMensual;
        this.numeroVentasalmes = numeroVentasalmes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(Double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public Integer getNumeroVentasalmes() {
        return numeroVentasalmes;
    }

    public void setNumeroVentasalmes(Integer numeroVentasalmes) {
        this.numeroVentasalmes = numeroVentasalmes;
    }
}
