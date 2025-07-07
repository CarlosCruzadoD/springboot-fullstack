package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Libro;

public interface ILibroService {
    public String guardarLibro(Libro libro);
    
    public List<Libro> cargarLibros();
    public List<Libro>cargarLibrosOrdenadas();
    public List<Libro>cargaLibrosFiltro(String param);
    public Libro buscaLibro(Long id);
    public String eliminarLibro(Long id);

}
