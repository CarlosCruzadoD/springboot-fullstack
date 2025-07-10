package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.proyectodesweb.proyectodesweb.Model.Entidad.Auth;
import com.proyectodesweb.proyectodesweb.Model.Entidad.JwtUtil;
import com.proyectodesweb.proyectodesweb.Model.Service.ITrabajadorService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

// Si se puede cambiar por AuthController
@Controller
public class LoginController {

    @Autowired
    private ITrabajadorService trabajadorService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/")
    public String inicio(RedirectAttributes flash) {
        return "redirect:/login";
    }

    @PostMapping("/login")
    public String mostrarLogin(Auth auth,
                        HttpServletResponse response,
                        RedirectAttributes flash) {
        
        String username = trabajadorService.validarCredenciales(auth.getEmail(), auth.getPassword());                    
        if (username == null) {
            flash.addFlashAttribute("error", "Credenciales inválidas");
            System.out.println("username: " + auth.getEmail());
            System.out.println("pass: " + auth.getPassword());
            return "index";
        }

        String token = jwtUtil.generarToken(username);
        Cookie cookie = new Cookie("jwt_token", token);
        Cookie cookieUsername = new Cookie("username", username);
        cookie.setHttpOnly(true);
        cookieUsername.setHttpOnly(true);
        cookie.setPath("/");
        cookieUsername.setPath("/");
        cookie.setMaxAge(3600); // 1 hora
        response.addCookie(cookie);
        response.addCookie(cookieUsername);

        return "redirect:/panel/";
        
    }
    @GetMapping("/login")
    public String mostrarFormularioLogin(Auth auth) {
        return "index"; // o "auth/login", según cómo llames a tu template
    }
    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("jwt_token", null);
        cookie.setPath("/");
        cookie.setMaxAge(0); // eliminar
        response.addCookie(cookie);
        return "redirect:/login";
    }
}
