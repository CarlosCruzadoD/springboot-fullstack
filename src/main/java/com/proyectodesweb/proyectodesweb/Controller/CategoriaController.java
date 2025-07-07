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
import com.proyectodesweb.proyectodesweb.Model.Service.ICategoriaService;
@Controller
@RequestMapping("/categorias")

public class CategoriaController {
    @Autowired
    private ICategoriaService categoriaService;
    @GetMapping("/")

    public String inicio(Model model){
        Categoria categoria = new Categoria();
        model.addAttribute("categoria",new Categoria());
        model.addAttribute("listaCategorias", categoriaService.cargarCategorias());
        return "categorias/inicio";
    }
    @PostMapping("/guardar")

    public String guardar(Categoria categoria,RedirectAttributes flash){
        String rpta=categoriaService.guardarCategoria(categoria);
        flash.addAttribute("mensaje", rpta);
        return "redirect:/categorias/";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id")Long id,RedirectAttributes flash){
        String rpta=categoriaService.eliminarCategoria(id);
        flash.addFlashAttribute("mensaje", rpta);
        return "redirect:/categorias/";
    }
    
   


}
