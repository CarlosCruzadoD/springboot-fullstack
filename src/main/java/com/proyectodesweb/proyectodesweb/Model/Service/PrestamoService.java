package com.proyectodesweb.proyectodesweb.Model.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.IPrestamoDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.EstadoPrestamo;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Prestamo;

@Service
public class PrestamoService implements IPrestamoService {

    @Autowired
    private IPrestamoDAO prestamoDAO;

    @Override
    public MensajeRespuesta guardarPrestamo(Prestamo prestamo) {
        try{
            if(prestamo.getCliente()== null|| prestamo.getTrabajador()== null|| prestamo.getLibro() == null ||
                prestamo.getFechaDevolucion()== null ){
                    return new MensajeRespuesta("Error", "Completar todo los campos");
            }
            if(prestamo.getP_state() == EstadoPrestamo.devuelto){
                prestamo.setFechaDevolucionReal(LocalDate.now());
            };
            if(prestamo.getFechaPrestamo() == null){
                prestamo.setFechaPrestamo(new Date());
            }
            if(prestamo.getId() == null){
                prestamoDAO.save(prestamo);
                return new MensajeRespuesta("success", "Prestamo guardado correctamente");
            }else{
                prestamoDAO.save(prestamo);
                return new MensajeRespuesta("edit", "Prestamo editado correctamente");
            }
    
        }catch(Exception e){
            return new MensajeRespuesta("Error", e.getMessage());
        }
    }

    @Override
    public List<Prestamo> cargarPrestamos() {
        return (List<Prestamo>) prestamoDAO.findAll();
    }

    @Override
    public String eliminarPrestamo(Long id) {
        prestamoDAO.deleteById(id);
        return "Se eliminó el Préstamo";
    }

    @Override
    public Prestamo buscarPrestamo(Long id) {
        return prestamoDAO.findById(id).get();
    }


    /* 
    @Autowired
    private IPrestamoDAO prestamoDAO;

    @Override
    public List<Prestamo> cargarPrestamos() {
        return (List<Prestamo>) prestamoDAO.findAll();
    }

    @Override
    public MensajeRespuesta guardarPrestamo(Prestamo prestamo) {
        try {
            if (prestamo.getP_state() == null) {
                prestamo.setP_state(EstadoPrestamo.activo);
            }
            if (prestamo.getId_prestamo() == null) {
                prestamoDAO.save(prestamo);
                return new MensajeRespuesta("success", "Préstamo registrado correctamente");
            } else {
                prestamoDAO.save(prestamo);
                return new MensajeRespuesta("edit", "Préstamo editado correctamente");
            }
        } catch (Exception e) {
            return new MensajeRespuesta("error", e.getMessage());
        }
    }

    @Override
    public Prestamo buscarPrestamo(Long id) {
        return prestamoDAO.findById(id).orElse(null);
    }

    @Override
    public MensajeRespuesta eliminarPrestamo(Long id) {
        try {
            prestamoDAO.deleteById(id);
            return new MensajeRespuesta("deleted", "Se eliminó el préstamo con éxito");
        } catch (Exception e) {
            return new MensajeRespuesta("error", e.getMessage());
        }
    }
    */
}