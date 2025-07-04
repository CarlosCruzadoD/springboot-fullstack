package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.ITrabajadorDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Trabajador;

@Service
public class TrabajadorService implements ITrabajadorService {


    @Autowired
    private ITrabajadorDAO trabajadorDAO;

    @Override
    public List<Trabajador> cargarTrabajadores() {
        return (List<Trabajador>)trabajadorDAO.findAll();

    }

    @Override
    public String guardarTrabajador(Trabajador trabajador) {
        try{
            trabajadorDAO.save(trabajador);
            return "Trabajador registrado correctamente";
        }catch(Exception e){
            return "Error: " + e.getMessage();
        }
    }

    @Override
    public Trabajador buscarTrabajador(Long id) {
        return trabajadorDAO.findById(id).get();
    }

    @Override
    public String eliminarTrabajador(Long id) {
        trabajadorDAO.deleteById(id);
        return "Se elimino el trabajador";
    }

}