package com.proyectodesweb.Configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.proyectodesweb.proyectodesweb.Middleware.JwtFiltro;

@Configuration
public class MiddlewareConfig {


    @Autowired
    private JwtFiltro filtro;

    @Bean
    public FilterRegistrationBean<JwtFiltro> filtroJwt() {
        FilterRegistrationBean<JwtFiltro> reg = new FilterRegistrationBean<>();
        reg.setFilter(filtro);
        reg.addUrlPatterns("/*"); // aplica a todas las rutas
        reg.setOrder(1);
        return reg;
    }
}
