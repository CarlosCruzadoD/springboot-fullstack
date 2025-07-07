package com.proyectodesweb.proyectodesweb.Model.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;

public interface ICategoriaDAO extends CrudRepository<Categoria,Long>{
    public List<Categoria> findAllByOrderByNombreAsc();
    @Query(value="SELECT*FROM categorias WHERE Nombre like?1 ",nativeQuery=true)
    public List<Categoria>cualquierNombre(String param);


}
