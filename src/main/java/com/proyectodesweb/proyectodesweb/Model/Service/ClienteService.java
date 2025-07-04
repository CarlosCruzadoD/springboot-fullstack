package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.IClienteDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Cliente;

@Service
public class ClienteService implements IClienteService{
    @Autowired
    private IClienteDAO clienteDAO;



    @Override
    public List<Cliente> cargarClientes() {
        return (List<Cliente>)clienteDAO.findAll();
    }

    @Override
    public String guardarCliente(Cliente cliente) {
        try{
            clienteDAO.save(cliente);
            return "Cliente registrado correctamente";
        }catch(Exception e){
            return "Error: " + e.getMessage();
        }
    }

    @Override
    public Cliente buscarCliente(Long id) {
        return clienteDAO.findById(id).get();
    }

    @Override
    public String eliminarCliente(Long id) {
        clienteDAO.deleteById(id);
        return "Se elimino el cliente";
    }

}
