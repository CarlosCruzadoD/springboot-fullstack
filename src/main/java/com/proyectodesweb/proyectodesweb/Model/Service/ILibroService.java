package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Libro;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;

public interface ILibroService {
    public MensajeRespuesta guardarLibro(Libro libro);
    public List<Libro> cargarLibros();
    public List<Libro>cargarLibrosOrdenadas();
    public List<Libro>cargaLibrosFiltro(String param);
    public Libro buscaLibro(Long id);
    public MensajeRespuesta eliminarLibro(Long id);

}
