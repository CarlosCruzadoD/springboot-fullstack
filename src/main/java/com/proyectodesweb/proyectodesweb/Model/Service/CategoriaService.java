package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.ICategoriaDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;

@Service
public class CategoriaService implements ICategoriaService {
    @Autowired
    private ICategoriaDAO categoriaDAO;

    @Override
    public String guardarCategoria(Categoria categoria) {
       try{
         String rpta="";
         if(categoria.getId()==null){
            rpta="Se actualizo informacion del libro";
         }else{
            rpta="Se actualizo la categoria";
         }
        

       }catch(Exception e){
        return "Error"+e.getMessage();
       }
       categoriaDAO.save(categoria);
       return "Se registro la categoria";
    }

    @Override
    public List<Categoria> cargarCategorias() {
       return(List<Categoria>)categoriaDAO.findAll();}

    @Override
    public String eliminarCategoria(Long id) {
      categoriaDAO.deleteById(id);
      return "SE ELIMINO LA CATEGORIA";
    }
    @Override
    public Categoria buscarCategoria(Long id) {
      return categoriaDAO.findById(id).orElse(null);

    

    

   }
    
    

}
