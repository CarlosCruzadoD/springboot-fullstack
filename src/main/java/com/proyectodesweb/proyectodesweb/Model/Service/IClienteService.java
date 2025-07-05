package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Cliente;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;

public interface IClienteService {

    public List<Cliente> cargarClientes();
    public MensajeRespuesta guardarCliente(Cliente cliente);
    public Cliente buscarCliente(Long id);
    public MensajeRespuesta eliminarCliente(Long id);
}
