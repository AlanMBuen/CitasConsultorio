package com.citasconsultorio.backend.Security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.citasconsultorio.backend.Models.Usuario;
import com.citasconsultorio.backend.Repository.UsuarioRepository;

@Component
public class UserDetailsServiceImpl implements UserDetailsService {
    public final UsuarioRepository repository;
    public UserDetailsServiceImpl(UsuarioRepository repository){
        this.repository=repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        Usuario usuario = repository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"+email));

        if (!usuario.isVerificado()){
            throw new UsernameNotFoundException("Usuario Inactivo");
        }

        return new User(usuario.getEmail(), usuario.getPassword(), List.of(new SimpleGrantedAuthority("ROLE_" + usuario.getRol().name())) );
    }
    
}
