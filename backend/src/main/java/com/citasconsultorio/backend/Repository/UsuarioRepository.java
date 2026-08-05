package com.citasconsultorio.backend.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.citasconsultorio.backend.Models.Usuario;
import com.citasconsultorio.backend.Models.Enums.RolUsuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmailIgnoreCase(String email);
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findByEmailContainingIgnoreCase(String email);
    List<Usuario> findByVerificado(boolean verificado);
    List<Usuario> findByRol(RolUsuario rol);
}
