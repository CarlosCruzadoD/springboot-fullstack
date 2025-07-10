package com.proyectodesweb.proyectodesweb.Model.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyectodesweb.proyectodesweb.Model.Dao.IClienteDAO;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Cliente;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;

@Service
public class ClienteService implements IClienteService{
    @Autowired
    private IClienteDAO clienteDAO;

    @Override
    public List<Cliente> cargarClientes() {
        return (List<Cliente>)clienteDAO.findAll();
    }

    @Override
    public MensajeRespuesta guardarCliente(Cliente cliente) {
        try{
            if(cliente.getNombre().equals("")|| cliente.getApellidos().equals("") || cliente.getDni().equals("")||
            cliente.getTelefono().equals("")|| cliente.getDireccion().equals("")|| cliente.getFecha().equals("") || 
            cliente.getEstado().equals("")){
                            return new MensajeRespuesta("Error", "Completar todos los campos");
            }
            if(cliente.getEstado() == "" || cliente.getEstado() == null){
                cliente.setEstado("activo");
            }
            if(cliente.getId_cliente() == null){
                clienteDAO.save(cliente);
                return new MensajeRespuesta("success", "Cliente registrado correctamente");
            }else{
                clienteDAO.save(cliente);
                return new MensajeRespuesta("edit", "Cliente editado correctamente");
            }
        }catch(Exception e){
            return new MensajeRespuesta("Error", e.getMessage());
        }
    }

    @Override
    public Cliente buscarCliente(Long id) {
        return clienteDAO.findById(id).get();
    }

    @Override
    public MensajeRespuesta eliminarCliente(Long id) {
        try{
            clienteDAO.deleteById(id);
            return new MensajeRespuesta("deleted", "Se elimino el cliente con exito");
        }catch(Exception e){
            return new MensajeRespuesta("Error", e.getMessage());
        }
    }
}
