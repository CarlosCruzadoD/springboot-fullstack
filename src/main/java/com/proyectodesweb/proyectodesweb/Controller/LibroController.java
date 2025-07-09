package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Libro;
import com.proyectodesweb.proyectodesweb.Model.Entidad.MensajeRespuesta;
import com.proyectodesweb.proyectodesweb.Model.Service.ICategoriaService;
import com.proyectodesweb.proyectodesweb.Model.Service.ILibroService;
import com.proyectodesweb.proyectodesweb.Model.Service.LibroService;

@Controller
@RequestMapping("/libro")
public class LibroController {
    @Autowired
    private ILibroService libroService;
    @Autowired
    private ICategoriaService categoriaService;
    @GetMapping("/")
    public String inicio(Model model){
        Libro libro=new Libro();
        model.addAttribute("libro",libro);
        model.addAttribute("listaCategorias", categoriaService.cargarCategorias());
        model.addAttribute("listaLibros",libroService.cargarLibros());
        return "libro/inicio";

    }
    @PostMapping("/guardar")
    public String guardar(Libro libro,RedirectAttributes flash){
        MensajeRespuesta mensaje=libroService.guardarLibro(libro);
        flash.addFlashAttribute("mensaje",mensaje.getMensaje());
        flash.addFlashAttribute("tipo",mensaje.getTipo());
        return "redirect:/libro/";
    }
    @GetMapping("/editar/{id}")
     public String editar(@PathVariable("id")Long id,Model model){
        Libro libro=libroService.buscaLibro(id);
        model.addAttribute("libro", libro);
        model.addAttribute("listaCategorias", categoriaService.cargarCategorias());
        model.addAttribute("listaLibros",libroService.cargarLibros());
        return "libro/inicio";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id")Long id,RedirectAttributes flash){
        MensajeRespuesta rpta=libroService.eliminarLibro(id);
        flash.addFlashAttribute("mensaje",rpta.getMensaje());
        flash.addFlashAttribute("tipo",rpta.getTipo());
        return "redirect:/libro/";
    }
    
    

}
