package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Categoria;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Service.ICategoriaService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
@Controller
@RequestMapping("/categorias")

public class CategoriaController {
    @Autowired
    private ICategoriaService categoriaService;
    @GetMapping("/")

    public String inicio(Model model, HttpServletRequest request){
        String username = (String) request.getAttribute("username");
        model.addAttribute("username",username);
        model.addAttribute("categoria",new Categoria());
        model.addAttribute("listaCategorias", categoriaService.cargarCategorias());
        return "categorias/inicio";
    }
    @PostMapping("/guardar")
    public String guardar(Categoria categoria,RedirectAttributes flash){
        MensajeRespuesta rpta=categoriaService.guardarCategoria(categoria);
        flash.addFlashAttribute("mensaje",rpta.getMensaje());
        flash.addFlashAttribute("tipo",rpta.getTipo());
        return "redirect:/categorias/";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id")Long id,RedirectAttributes flash){
        MensajeRespuesta rpta=categoriaService.eliminarCategoria(id);
        flash.addFlashAttribute("mensaje",rpta.getMensaje());
        flash.addFlashAttribute("tipo",rpta.getTipo());
        return "redirect:/categorias/";
    }
    @GetMapping("/editar/{id}")
    public String editarCategoria(@PathVariable("id") Long id, Model model) {
        Categoria categoria = categoriaService.buscarCategoria(id);
        model.addAttribute("categoria", categoria);
        model.addAttribute("listaCategorias", categoriaService.cargarCategorias());
        return "categorias/inicio";
    }
}
