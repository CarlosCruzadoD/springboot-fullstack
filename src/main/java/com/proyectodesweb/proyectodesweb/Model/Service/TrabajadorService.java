package com.proyectodesweb.proyectodesweb.Model.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.ITrabajadorDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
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
    public MensajeRespuesta guardarTrabajador(Trabajador trabajador) {
        try{
            if(trabajador.getNombre().equals("")|| 
                trabajador.getApellidos().equals("")|| 
                trabajador.getContrasena().equals("")|| 
                trabajador.getDni().equals("")|| 
                trabajador.getEmail().equals("")|| 
                trabajador.getRol().equals("")|| 
                trabajador.getTelefono().equals("")){
                return new MensajeRespuesta("Error", "Completar todo los campos");
            }
            if(trabajador.getEstado() == "" || trabajador.getEstado() == null){
                trabajador.setEstado("activo");
            }
            if(trabajador.getFecha() == null){
                trabajador.setFecha(LocalDateTime.now());
            }
            if(trabajador.getId_trabajador() == null){
                trabajadorDAO.save(trabajador);
                return new MensajeRespuesta("success", "Trabajador guardado correctamente");
            }else{
                trabajadorDAO.save(trabajador);
                return new MensajeRespuesta("edit", "Trabajador editado correctamente");
            }
        }catch(Exception e){
            return new MensajeRespuesta("Error", e.getMessage());
        }
    }

    @Override
    public Trabajador buscarTrabajador(Long id) {
        return trabajadorDAO.findById(id).get();
    }

    @Override
    public MensajeRespuesta eliminarTrabajador(Long id) {
        try{
            trabajadorDAO.deleteById(id);
            return new MensajeRespuesta("deleted", "El trabajador se elimino correctamente");
        }catch(Exception e){
            return new MensajeRespuesta("Error", e.getMessage());
        }
    }

    @Override
    public String validarCredenciales(String email, String password) {
        Trabajador t = trabajadorDAO.findByEmail(email);
        if (t == null) {
            System.out.println("t: " + t);
            return null;
        };
        if (password.equals(t.getContrasena())) {
            return t.getNombre(); 
            
        }else{
            System.out.println("passs: " + t.getContrasena());
            return null;
        }
        
    }
}