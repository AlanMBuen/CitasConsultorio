package com.citasconsultorio.backend.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.citasconsultorio.backend.Dtos.LoginDto;
import com.citasconsultorio.backend.Dtos.UsuarioDto;
import com.citasconsultorio.backend.Exceptions.CredencialesErroneasException;
import com.citasconsultorio.backend.Exceptions.RecursoDuplicadoException;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Usuario;
import com.citasconsultorio.backend.Models.Enums.RolUsuario;
import com.citasconsultorio.backend.Repository.UsuarioRepository;
import com.citasconsultorio.backend.ResponseDtos.AuthResponseDto;
import com.citasconsultorio.backend.Security.JwtUtil;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@CrossOrigin(origins = "htpp://localhost:4200")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody @Valid LoginDto login){
        try {
            authenticationManager.authenticate(
                 new UsernamePasswordAuthenticationToken(login.getEmail(), login.getPassword())
            );
        } catch (org.springframework.security.authentication.BadCredentialsException e) {
            throw new CredencialesErroneasException("Email o contraseña incorrectos");
        }

        Usuario usuario = usuarioRepository.findByEmail(login.getEmail())
            .orElseThrow(()-> new RecursoNoEncontradoException("Usuario no encontrado"));

        String token = jwtUtil.generatedToken(usuario.getEmail(), usuario.getRol().name());

        return ResponseEntity.ok(new AuthResponseDto(token, usuario.getEmail(), usuario.getRol().name()));
    }

    @PostMapping("/registro")
    public ResponseEntity<AuthResponseDto> registro(@RequestBody @Valid UsuarioDto usuariodto){
        if (usuarioRepository.existsByEmailIgnoreCase(usuariodto.getEmail())) {
            throw new RecursoDuplicadoException("Ya existe un usuario con este email");
        }

        Usuario usuario = new Usuario();
        usuario.setEmail(usuariodto.getEmail());
        usuario.setPassword(passwordEncoder.encode(usuariodto.getPassword())); //hasheo de contraseña
        usuario.setRol(RolUsuario.PACIENTE);
        usuario.setVerificado(false); //pendiente confirmacion

        usuarioRepository.save(usuario);

        String token = jwtUtil.generatedToken(usuario.getEmail(), usuario.getRol().name());

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new AuthResponseDto(token, usuario.getEmail(), usuario.getRol().name()));
    }
}
