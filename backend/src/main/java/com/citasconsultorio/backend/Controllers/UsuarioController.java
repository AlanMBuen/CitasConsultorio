package com.citasconsultorio.backend.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.citasconsultorio.backend.Dtos.UsuarioDto;
import com.citasconsultorio.backend.Models.Enums.RolUsuario;
import com.citasconsultorio.backend.ResponseDtos.UsuarioResponseDto;
import com.citasconsultorio.backend.Services.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping("")
    public ResponseEntity<List<UsuarioResponseDto>> obtenerTodos(){
        return ResponseEntity.ok(usuarioService.obtenerTodos());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<UsuarioResponseDto> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    @GetMapping("/correo/{correo}")
    public ResponseEntity<List<UsuarioResponseDto>> obtenerPorNombre(@PathVariable String correo){
        return ResponseEntity.ok(usuarioService.obtenerPorCorreo(correo));
    }

    @GetMapping("/rol/{rol}")
    public ResponseEntity<List<UsuarioResponseDto>> obtenerPorRol(@PathVariable RolUsuario rol){
        return ResponseEntity.ok(usuarioService.obtenerPorRol(rol));
    }

    @PostMapping("/crear")
    public ResponseEntity<UsuarioResponseDto> crearUsuario(@RequestBody @Valid UsuarioDto nuevoUsuario){
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crearUsuario(nuevoUsuario));
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<UsuarioResponseDto> edicionUsuario(@PathVariable Long id, @RequestBody @Valid UsuarioDto edicionUsuario){
        return ResponseEntity.ok(usuarioService.editarUsuario(id, edicionUsuario));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id){
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
