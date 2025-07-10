package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.ILibroDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Libro;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;

@Service
public class LibroService implements ILibroService {
    @Autowired
    private ILibroDAO libroDAO;

    @Autowired
    private ICategoriaService categoriaService;

    @Override
    public MensajeRespuesta guardarLibro(Libro libro) {
        try {
            if(libro.getAutor().equals("") || libro.getAño() == 00 || libro.getCategoria()== null || libro.getEditorial().equals("") 
            || libro.getPrice() == 00 || libro.getTitulo().equals("") || libro.getStock()== 0){
                 return new MensajeRespuesta("Error", "Completar todo los campos");
            }
            Long idCategoria = libro.getCategoria().getId();
            var categoriaBD = categoriaService.buscarCategoria(idCategoria);

            if (categoriaBD == null) {
                return new MensajeRespuesta("Error", "La categoría no existe");
            }
            libro.setCategoria(categoriaBD);
            if (libro.getId() == null) {
                libroDAO.save(libro);
                return new MensajeRespuesta("success", "Se registró el libro exitosamente");
            } else {
                libroDAO.save(libro);
                return new MensajeRespuesta("edit", "Libro editado correctamente");
            }

        } catch (Exception e) {
            return new MensajeRespuesta("Error", e.getMessage());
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
    public MensajeRespuesta eliminarLibro(Long id) {
        try{
            libroDAO.deleteById(id);
            return new MensajeRespuesta("deleted", "Se elimino el Libro con exito");
        }catch(Exception e){
         return new MensajeRespuesta("Error", e.getMessage());
      }
    }
    


}
