package com.citasconsultorio.backend.Controllers;

import java.time.LocalDate;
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

import com.citasconsultorio.backend.Dtos.PacienteDto;
import com.citasconsultorio.backend.ResponseDtos.PacienteResponseDto;
import com.citasconsultorio.backend.Services.PacienteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "http://localhost:4200")
public class PacienteController {
    private final PacienteService pacienteService;

    @GetMapping()
    public ResponseEntity<List<PacienteResponseDto>> obtenerTodos(){
        return ResponseEntity.ok(pacienteService.obtenerTodos());
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<PacienteResponseDto> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(pacienteService.obtenerPorId(id));
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<PacienteResponseDto>> obtenerPorNombre(@PathVariable String nombre){
        return ResponseEntity.ok(pacienteService.obtenerPorNombre(nombre));
    }

    @GetMapping("/apellidoPaterno/{apellidoPaterno}")
    public ResponseEntity<List<PacienteResponseDto>> obtenerPorApellidoPaterno(@PathVariable String apellidoPaterno){
        return ResponseEntity.ok(pacienteService.obtenerPorApellidoPaterno(apellidoPaterno));
    }

    @GetMapping("/fechaNacimiento/{fechaInicio}/{fechaFin}")
    public ResponseEntity<List<PacienteResponseDto>> obtenerPorFechaNacimiento(@PathVariable LocalDate fechaInicio, @PathVariable LocalDate fechaFin){
        return ResponseEntity.ok(pacienteService.obtenerPorFechaNacimiento(fechaInicio, fechaFin));
    }

    @GetMapping("/usuarioId/{usuarioId}")
    public ResponseEntity<List<PacienteResponseDto>> obtenerPorUsuarioId(@PathVariable Long usuarioId){
        return ResponseEntity.ok(pacienteService.obtenerPorUsuarioId(usuarioId));
    }

    @GetMapping("/usuarioNombre/{usuarioNombre}")
    public ResponseEntity<List<PacienteResponseDto>> obtenerPorUsuarioNombre(@PathVariable String usuarioNombre){
        return ResponseEntity.ok(pacienteService.obtenerPorUsuarioNombre(usuarioNombre));
    }

    @PostMapping("/crear")
    public ResponseEntity<PacienteResponseDto> crearPaciente(@RequestBody @Valid PacienteDto nuevoPaciente){
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.crearPaciente(nuevoPaciente));
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<PacienteResponseDto> editarPaciente(@PathVariable Long id, @RequestBody @Valid PacienteDto edicionPaciente){
        return ResponseEntity.ok(pacienteService.editarPaciente(id, edicionPaciente));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarPaciente(@PathVariable Long id){
        pacienteService.eliminarPaciente(id);
        return ResponseEntity.noContent().build();
    }
}
