package com.citasconsultorio.backend.Security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtUtil util;
    public JwtAuthFilter(JwtUtil util){
        this.util=util;
    }

    @Override
    public void doFilterInternal(HttpServletRequest requerimiento, HttpServletResponse respuesta, FilterChain filtro)

    throws IOException, ServletException{

        // String path = requerimiento.getRequestURI();

        // if(path.equals("/api/login") ||
        // //path.equals("/api/usuarios/**") ||
        // path.startsWith("/h2-console/**") ){
        //     filtro.doFilter(requerimiento, respuesta);
        //     return;
        // }

        try{

        String autentico = requerimiento.getHeader("Authorization");
        if(autentico!=null && autentico.startsWith("Bearer ")){
            String token = autentico.substring(7);
            String email=util.extractEmail(token);
            String rol=util.extractRol(token);

            if(email!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                if (util.validateToken(token, email)) {
                    SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_"+rol);

                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(email, null, List.of(authority));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        }
        filtro.doFilter(requerimiento, respuesta);

        } catch (Exception e){
            respuesta.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            respuesta.getWriter().write("Token invalido o expirado");
        }

    }
}
