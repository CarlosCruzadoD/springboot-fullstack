package com.proyectodesweb.proyectodesweb.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Entidad.Trabajador;
import com.proyectodesweb.proyectodesweb.Model.Service.ITrabajadorService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/trabajador")
public class TrabajadorController {

    @Autowired
    private ITrabajadorService trabajadorService;

    @GetMapping("/")
    public String inicio(Model model, HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        model.addAttribute("username",username);
        Trabajador trabajador = new Trabajador();
        model.addAttribute(trabajador);
        model.addAttribute("listaTrabajadores", trabajadorService.cargarTrabajadores());
        return "trabajador/inicio";
    }

    @PostMapping("/guardar")
    public String guardar(Trabajador trabajador, RedirectAttributes flash) {
        MensajeRespuesta mensaje = trabajadorService.guardarTrabajador(trabajador);
        flash.addFlashAttribute("mensaje",mensaje.getMensaje());
        flash.addFlashAttribute("tipo",mensaje.getTipo());
        return "redirect:/trabajador/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model){
        Trabajador trabajador = trabajadorService.buscarTrabajador(id);
        model.addAttribute("listaTrabajadores", trabajadorService.cargarTrabajadores());
        model.addAttribute(trabajador);
        return "trabajador/inicio";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id, RedirectAttributes flash){
        Trabajador trabajador = trabajadorService.buscarTrabajador(id);
        if (trabajador.getEstado().equals("activo")) {
            trabajador.setEstado("inactivo");
            trabajadorService.guardarTrabajador(trabajador);
        }else{
            MensajeRespuesta rpta = trabajadorService.eliminarTrabajador(id);
            flash.addFlashAttribute("mensaje",rpta.getMensaje());
            flash.addFlashAttribute("tipo",rpta.getTipo());
        }
        return "redirect:/trabajador/";
    }

}
