package com.proyectodesweb.proyectodesweb.Model.Entidad;

import java.io.Serializable;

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
    private String t_name;

    @Column(name = "t_lastname")
    private String t_lastname;

    @Column(name = "t_email")
    private String t_email;

    @Column(name = "t_dni")
    private String t_dni;

    @Column(name = "t_password")
    private String t_password;

    @Column(name = "t_phone")
    private String t_phone;

    @Column(name = "t_rol")
    private String t_rol;

    @Column(name = "t_date")
    private String t_date;

    @Column(name = "t_state")
    private String t_state;

    public Long getId_trabajador() {
        return id_trabajador;
    }

    public void setId_trabajador(Long id_trabajador) {
        this.id_trabajador = id_trabajador;
    }

    public String getT_name() {
        return t_name;
    }

    public void setT_name(String t_name) {
        this.t_name = t_name;
    }

    public String getT_lastname() {
        return t_lastname;
    }

    public void setT_lastname(String t_lastname) {
        this.t_lastname = t_lastname;
    }

    public String getT_email() {
        return t_email;
    }

    public void setT_email(String t_email) {
        this.t_email = t_email;
    }

    public String getT_dni() {
        return t_dni;
    }

    public void setT_dni(String t_dni) {
        this.t_dni = t_dni;
    }

    public String getT_password() {
        return t_password;
    }

    public void setT_password(String t_password) {
        this.t_password = t_password;
    }

    public String getT_phone() {
        return t_phone;
    }

    public void setT_phone(String t_phone) {
        this.t_phone = t_phone;
    }

    public String getT_rol() {
        return t_rol;
    }

    public void setT_rol(String t_rol) {
        this.t_rol = t_rol;
    }

    public String getT_date() {
        return t_date;
    }

    public void setT_date(String t_date) {
        this.t_date = t_date;
    }

    public String getT_state() {
        return t_state;
    }

    public void setT_state(String t_state) {
        this.t_state = t_state;
    }

}
