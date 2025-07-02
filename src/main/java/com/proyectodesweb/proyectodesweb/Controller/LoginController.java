package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Si se puede cambiar por AuthController
@Controller
public class LoginController {

    @GetMapping("/")
    public String inicio(RedirectAttributes flash) {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String mostrarLogin(Model model) {
        model.addAttribute("modo", "login");
        return "index";
    }
    
    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("modo", "register");
        return "index";
    }

}
