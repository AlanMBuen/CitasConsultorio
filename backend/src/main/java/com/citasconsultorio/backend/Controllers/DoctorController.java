package com.citasconsultorio.backend.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.citasconsultorio.backend.Dtos.DoctorDto;
import com.citasconsultorio.backend.ResponseDtos.DoctorResponseDto;
import com.citasconsultorio.backend.Services.DoctorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctores")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class DoctorController {
    private final DoctorService doctorService;

    @GetMapping()
    public ResponseEntity<List<DoctorResponseDto>> obtenerTodos(){
        return ResponseEntity.ok(doctorService.obtenerTodos());
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<DoctorResponseDto> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(doctorService.obtenerPorId(id));
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<DoctorResponseDto>> obtenerPorNombre(@PathVariable String nombre){
        return ResponseEntity.ok(doctorService.obtenerPorNombre(nombre));
    }

    @GetMapping("/apellidoPaterno/{apellidoPaterno}")
    public ResponseEntity<List<DoctorResponseDto>> obtenerPorApellidoPaterno(@PathVariable String apellidoPaterno){
        return ResponseEntity.ok(doctorService.obtenerPorApellidoPaterno(apellidoPaterno));
    }

    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<DoctorResponseDto>> obtenerPorEspecialidad(@PathVariable String especialidad){
        return ResponseEntity.ok(doctorService.obtenerPorEspecialidad(especialidad));
    }


    @GetMapping("/usuarioId/{usuarioId}")
    public ResponseEntity<List<DoctorResponseDto>> obtenerPorUsuarioId(@PathVariable Long usuarioId){
        return ResponseEntity.ok(doctorService.obtenerPorUsuarioId(usuarioId));
    }

    @GetMapping("/usuarioNombre/{usuarioNombre}")
    public ResponseEntity<List<DoctorResponseDto>> obtenerPorUsuarioNombre(@PathVariable String usuarioNombre){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.obtenerPorUsuarioNombre(usuarioNombre));
    }

    @PostMapping("/crear")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DoctorResponseDto> crearDoctor(@RequestBody @Valid DoctorDto nuevoDoctor){
        return ResponseEntity.ok(doctorService.crearDoctor(nuevoDoctor));
    }

    @PutMapping("/editar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DoctorResponseDto> editarDoctor(@PathVariable Long id, @RequestBody @Valid DoctorDto edicionDoctor){
        return ResponseEntity.ok(doctorService.editarDoctor(id, edicionDoctor));
    }

    @DeleteMapping("/eliminar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminarDoctor(@PathVariable Long id){
        doctorService.eliminarDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
