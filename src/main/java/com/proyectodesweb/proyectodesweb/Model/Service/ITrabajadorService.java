package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Trabajador;

public interface ITrabajadorService {

    public List<Trabajador> cargarTrabajadores();
    public MensajeRespuesta guardarTrabajador(Trabajador trabajador);
    public Trabajador buscarTrabajador(Long id);
    public MensajeRespuesta eliminarTrabajador(Long id);
    public String validarCredenciales(String email, String password);

}
