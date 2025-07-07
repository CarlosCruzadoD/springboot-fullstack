package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;

public interface ICategoriaService {
    public String guardarCategoria(Categoria categoria);
    public List<Categoria>cargarCategorias();
    public String eliminarCategoria(Long id);
    public Categoria buscarCategoria(Long id);


}
