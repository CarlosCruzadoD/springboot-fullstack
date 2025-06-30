package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Trabajador;

public interface ITrabajadorService {

    public List<Trabajador> cargarTrabajadores();
    public String guardarTrabajador(Trabajador trabajador);
    public Trabajador buscarTrabajador(Long id);
    public String eliminarTrabajador(Long id);

}
