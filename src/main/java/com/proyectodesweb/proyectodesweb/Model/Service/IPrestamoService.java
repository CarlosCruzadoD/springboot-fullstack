package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
//import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Prestamo;

public interface IPrestamoService {

    public MensajeRespuesta guardarPrestamo(Prestamo prestamo);
    public List<Prestamo> cargarPrestamos();
    public String eliminarPrestamo(Long id);
    public Prestamo buscarPrestamo(Long id);
    /* 
    MensajeRespuesta guardarPrestamo(Prestamo prestamo);
    Prestamo buscarPrestamo(Long id);
    MensajeRespuesta eliminarPrestamo(Long id);
    */
}