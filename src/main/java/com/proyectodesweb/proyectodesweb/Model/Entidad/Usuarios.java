package com.proyectodesweb.proyectodesweb.Model.Entidad;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuarios")
public class Usuarios implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Usuario")
    private Long id_Usuario;

    @Column(name = "Nombre")
    private String Nombre;

    @Column(name = "Apellido")
    private String Apellido;

    @Column(name = "DNI")
    private Long DNI;

    @Column(name = "Telefono")
    private String Telefono;

    @Column(name = "Direccion")
    private String Direccion;

    @Column(name = "Correo")
    private String Correo;

    @Column(name = "Contrasena")
    private String Contrasena;

}
