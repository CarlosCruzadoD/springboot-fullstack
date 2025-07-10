package com.proyectodesweb.proyectodesweb.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Cliente;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Service.IClienteService;

import jakarta.servlet.http.HttpServletRequest;


@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    @GetMapping("/")
    public String inicio(Model model, HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        model.addAttribute("username",username);
        Cliente cliente = new Cliente();
        model.addAttribute(cliente);
        model.addAttribute("listaClientes", clienteService.cargarClientes());
        return "cliente/inicio";
    }

    @PostMapping("/guardar")
    public String guardar(Cliente cliente, RedirectAttributes flash) {
        MensajeRespuesta mensaje = clienteService.guardarCliente(cliente);
        flash.addFlashAttribute("mensaje",mensaje.getMensaje());
        flash.addFlashAttribute("tipo",mensaje.getTipo());
        return "redirect:/cliente/";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash){
        Cliente cliente = clienteService.buscarCliente(id);
        if (cliente.getEstado().equals("activo")) {
            cliente.setEstado("inactivo");
            clienteService.guardarCliente(cliente);
        }
        else{
            MensajeRespuesta respuesta = clienteService.eliminarCliente(id);
        flash.addFlashAttribute("mensaje",respuesta.getMensaje());
        flash.addFlashAttribute("tipo",respuesta.getTipo());
        }
        return "redirect:/cliente/";
    }

    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable("id") Long id, Model model) {
        Cliente cliente = clienteService.buscarCliente(id);
        model.addAttribute("cliente", cliente);
        model.addAttribute("listaClientes", clienteService.cargarClientes());
        return "cliente/inicio";
    }

}
