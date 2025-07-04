package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Cliente;

public interface IClienteService {

    public List<Cliente> cargarClientes();
    public String guardarCliente(Cliente cliente);
    public Cliente buscarCliente(Long id);
    public String eliminarCliente(Long id);
}
