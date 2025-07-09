package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;

public interface ICategoriaService {
    public MensajeRespuesta guardarCategoria(Categoria categoria);
    public List<Categoria>cargarCategorias();
    public MensajeRespuesta eliminarCategoria(Long id);
    public Categoria buscarCategoria(Long id);


}
