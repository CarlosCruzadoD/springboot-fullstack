package com.proyectodesweb.proyectodesweb.Model.Dao;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Trabajador;

public interface ITrabajadorDAO extends CrudRepository<Trabajador,Long> {
    @Query(value = "SELECT *  FROM Trabajadores WHERE t_email = ?1 ", nativeQuery = true)
    public Trabajador findByEmail(String email);
}
