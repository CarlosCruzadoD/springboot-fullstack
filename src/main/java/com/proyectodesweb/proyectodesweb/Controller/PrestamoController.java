package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Prestamo;
import com.proyectodesweb.proyectodesweb.Model.Service.IClienteService;
import com.proyectodesweb.proyectodesweb.Model.Service.ILibroService;
import com.proyectodesweb.proyectodesweb.Model.Service.ITrabajadorService;
import com.proyectodesweb.proyectodesweb.Model.Service.IPrestamoService;

@Controller
@RequestMapping("/prestamo")
public class PrestamoController {

    @Autowired
    private IPrestamoService prestamoService;

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private ITrabajadorService trabajadorService;

    @Autowired
    private ILibroService libroService;

    @GetMapping("/")
    public String inicio(Model model) {
        Prestamo prestamo = new Prestamo();
        model.addAttribute("prestamo", prestamo);
        model.addAttribute("listaClientes", clienteService.cargarClientes());
        model.addAttribute("listaTrabajadores", trabajadorService.cargarTrabajadores());
        model.addAttribute("listaLibros", libroService.cargarLibros());
        model.addAttribute("listaPrestamos", prestamoService.cargarPrestamos());
        return "prestamo/inicio";
    }

    @PostMapping("/guardar")
    public String guardar(Prestamo prestamo, RedirectAttributes flash) {
        MensajeRespuesta mensaje = prestamoService.guardarPrestamo(prestamo);
        flash.addFlashAttribute("mensaje",mensaje.getMensaje());
        return "redirect:/prestamo/";
        
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id, RedirectAttributes flash){
        String rpta = prestamoService.eliminarPrestamo(id);
        flash.addFlashAttribute("mensaje", rpta);
        return "redirect:/prestamo/";
    }

    @GetMapping("/editar/{id}")
    public String editarPrestamo(@PathVariable("id") Long id, Model model) {
        Prestamo prestamo = prestamoService.buscarPrestamo(id);
        model.addAttribute("prestamo", prestamo);
        model.addAttribute("listaPrestamos", prestamoService.cargarPrestamos());
        model.addAttribute("listaClientes", clienteService.cargarClientes());
        model.addAttribute("listaTrabajadores", trabajadorService.cargarTrabajadores());
        model.addAttribute("listaLibros", libroService.cargarLibros());
        return "prestamo/inicio";
    }
}

