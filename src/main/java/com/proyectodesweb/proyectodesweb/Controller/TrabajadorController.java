package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Trabajador;
import com.proyectodesweb.proyectodesweb.Model.Service.ITrabajadorService;


@Controller
@RequestMapping("/trabajador")
public class TrabajadorController {

    @Autowired
    private ITrabajadorService trabajadorService;

    @GetMapping("/")
    public String inicio(Model model) {
        Trabajador trabajador = new Trabajador();
        model.addAttribute("listaTrabajadores", trabajadorService.cargarTrabajadores());
        return "trabajador/inicio";
    }
    
}
