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
import com.proyectodesweb.proyectodesweb.Model.Service.IClienteService;


@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    @GetMapping("/")
    public String inicio(Model model) {
        Cliente cliente = new Cliente();
        model.addAttribute(cliente);
        model.addAttribute("listaClientes", clienteService.cargarClientes());
        return "cliente/inicio";
    }

    @PostMapping("/guardar")
    public String guardar(Cliente cliente, RedirectAttributes flash) {
        String mensaje = clienteService.guardarCliente(cliente);
        flash.addFlashAttribute("mensaje",mensaje);
        return "redirect:/cliente/";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash){
        String respuesta = clienteService.eliminarCliente(id);
        flash.addFlashAttribute("respuesta",respuesta);
        return "redirect:/cliente/";
    }

    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable("id") Long id, Model model) {
        Cliente cliente = clienteService.buscarCliente(id);
        model.addAttribute("cliente", cliente);
        return "cliente/editar";
    }

}
