package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;

import com.proyectodesweb.proyectodesweb.Model.Dao.ILibroDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Libro;

@Service
public class LibroService implements ILibroService {
    @Autowired
    private ILibroDAO libroDAO;

    @Autowired
    private ICategoriaService categoriaService;

    @Override
public String guardarLibro(Libro libro) {
    try {
        Long idCategoria = libro.getCategoria().getId();
        var categoriaBD = categoriaService.buscarCategoria(idCategoria);

        if (categoriaBD == null) {
            return "Error: La categoría no existe";
        }

        // 🔧 Asigna la categoría real al libro (evita error de Hibernate)
        libro.setCategoria(categoriaBD);

        // 💾 Guarda el libro
        libroDAO.save(libro);

        if (libro.getId() == null) {
            return "Se registró el libro exitosamente";
        } else {
            return "Se actualizo con exito";
        }

    } catch (Exception e) {
        return "Error: " + e.getMessage();
    }
}


    @Override
    public List<Libro> cargarLibros() {
      return (List<Libro>)libroDAO.findAll();
    }

    @Override
    public List<Libro> cargarLibrosOrdenadas() {
        return libroDAO.findAllByOrderByTituloAsc();

    }

    @Override
    public List<Libro> cargaLibrosFiltro(String param) {
      return libroDAO.findByTitulo(param);
    }

    @Override
    public Libro buscaLibro(Long id) {
        return libroDAO.findById(id).get();
        
    }

    @Override
    public String eliminarLibro(Long id) {
        libroDAO.deleteById(id);
        return "Se elimino el libro";
    }
    


}
