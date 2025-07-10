package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.ICategoriaDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;

@Service
public class CategoriaService implements ICategoriaService {
    @Autowired
    private ICategoriaDAO categoriaDAO;

    @Override
    public MensajeRespuesta guardarCategoria(Categoria categoria) {
       try{
         if(categoria.getNombre().equals("")|| categoria.getDescripcion().equals("")){
            return new MensajeRespuesta("Error", "Completar todo los campos");
         }
         if(categoria.getId()==null){
            categoriaDAO.save(categoria);
            return new MensajeRespuesta("success", "Categoria registrado correctamente");
         }else{
            categoriaDAO.save(categoria);
            return new MensajeRespuesta("edit", "Categoria editada correctamente");
         }
       }catch(Exception e){
        return new MensajeRespuesta("Error", e.getMessage());
       }
    }

    @Override
    public List<Categoria> cargarCategorias() {
       return(List<Categoria>)categoriaDAO.findAll();}

    @Override
    public MensajeRespuesta eliminarCategoria(Long id) {
      try{
         categoriaDAO.deleteById(id);
         return new MensajeRespuesta("deleted", "Se elimino la Categoria con exito");
      }catch(Exception e){
         return new MensajeRespuesta("Error", e.getMessage());
      }
    }
    @Override
    public Categoria buscarCategoria(Long id) {
      return categoriaDAO.findById(id).orElse(null);
   }
}
