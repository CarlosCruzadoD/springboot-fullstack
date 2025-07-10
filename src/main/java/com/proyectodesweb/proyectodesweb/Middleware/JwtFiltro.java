package com.proyectodesweb.proyectodesweb.Middleware;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.proyectodesweb.proyectodesweb.Model.Entidad.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFiltro extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain)
                                    throws ServletException, IOException {
        String path = request.getRequestURI();
        //Rutas permitidas
        if (path.equals("/login") || path.equals("/logout") ) {
            filterChain.doFilter(request, response);
            return;
        }
        // Buscar JWT en cookie
        Cookie[] cookies = request.getCookies();
        String token = null;
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("jwt_token".equals(c.getName())) {
                    token = c.getValue();
                    break;
                }
            }
        }
        if (token != null && jwtUtil.esValido(token)) {
            // continuar
            String username = jwtUtil.getUsername(token);
            request.setAttribute("username", username);
            filterChain.doFilter(request, response);
        } else {
            // redirigir al login si no hay token o es inválido
            response.sendRedirect("/login");
        }                            
    }

}
