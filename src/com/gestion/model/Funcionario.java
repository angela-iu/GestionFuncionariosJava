package com.gestion.model;

import java.util.Date;

public class Funcionario {
    private int id;
    private String cedula;
    private String nombres;
    private String apellidos;
    private int tipoDocumentoId;
    private int estadoCivilId;
    private String genero;
    private String direccion;
    private String telefono;
    private Date fechaNacimiento;

    // Constructores
    public Funcionario() {}

    public Funcionario(int id, String cedula, String nombres, String apellidos, int tipoDocumentoId, int estadoCivilId, String genero, String direccion, String telefono, Date fechaNacimiento) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tipoDocumentoId = tipoDocumentoId;
        this.estadoCivilId = estadoCivilId;
        this.genero = genero;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public int getTipoDocumentoId() { return tipoDocumentoId; }
    public void setTipoDocumentoId(int tipoDocumentoId) { this.tipoDocumentoId = tipoDocumentoId; }
    public int getEstadoCivilId() { return estadoCivilId; }
    public void setEstadoCivilId(int estadoCivilId) { this.estadoCivilId = estadoCivilId; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}