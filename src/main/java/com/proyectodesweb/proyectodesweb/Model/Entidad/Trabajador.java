package com.proyectodesweb.proyectodesweb.Model.Entidad;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Trabajadores")
public class Trabajador implements Serializable{

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    @Column(name = "id_trabajador")
    private Long id_trabajador;

    @Column(name = "t_name")
    private String nombre;

    @Column(name = "t_lastname")
    private String apellidos;

    @Column(name = "t_email")
    private String email;

    @Column(name = "t_dni")
    private String dni;

    @Column(name = "t_password")
    private String contrasena;

    @Column(name = "t_phone")
    private String telefono;

    @Column(name = "t_rol")
    private String rol;

    @Column(name = "t_date")
    private LocalDateTime fecha;

    @Column(name = "t_state")
    private String estado;

    public Long getId_trabajador() {
        return id_trabajador;
    }

    public void setId_trabajador(Long id_trabajador) {
        this.id_trabajador = id_trabajador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
