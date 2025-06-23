package com.proyectodesweb.proyectodesweb.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class PanelController {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }
    

}
