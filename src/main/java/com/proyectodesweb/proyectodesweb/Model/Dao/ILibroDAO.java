package com.proyectodesweb.proyectodesweb.Model.Dao;


import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Libro;

public interface ILibroDAO extends CrudRepository<Libro,Long> {

    List<Libro> findAllByOrderByTituloAsc();
    @Query (value = "SELECT*FROM libros WHERE Titulo like?1",nativeQuery =true )

    List<Libro> findByTitulo(String titulo);
 

}
