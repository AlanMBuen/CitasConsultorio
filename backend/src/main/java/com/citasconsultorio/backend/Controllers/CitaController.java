package com.citasconsultorio.backend.Controllers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.citasconsultorio.backend.Dtos.CitaDto;
import com.citasconsultorio.backend.Models.Enums.EstadoCita;
import com.citasconsultorio.backend.ResponseDtos.CitaResponseDto;
import com.citasconsultorio.backend.Services.CitaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/citas")
@CrossOrigin(origins = "http://localhost:4200")
public class CitaController {
    private final CitaService citaService;

    @GetMapping()
    public ResponseEntity<List<CitaResponseDto>> obtenerTodos(){
        return ResponseEntity.ok(citaService.obtenerTodos());
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<CitaResponseDto> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(citaService.obtenerPorId(id));
    }

    @GetMapping("/fecha/{fechaInicio}/{fechaFin}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorFecha(@PathVariable LocalDate fechaInicio, @PathVariable LocalDate fechaFin){
        return ResponseEntity.ok(citaService.obtenerPorFecha(fechaInicio, fechaFin));
    }

    @GetMapping("/horaInicio/{horaInicio}/{horaFin}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorHoraInicio(@PathVariable LocalTime fechaInicio, @PathVariable LocalTime fechaFin){
        return ResponseEntity.ok(citaService.obtenerPorHoraInicio(fechaInicio, fechaFin));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorEstado(@PathVariable EstadoCita estado){
        return ResponseEntity.ok(citaService.obtenerPorEstado(estado));
    }

    @GetMapping("/doctorId/{doctorId}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorDoctorId(@PathVariable Long doctorId){
        return ResponseEntity.ok(citaService.obtenerPorDoctorId(doctorId));
    }

    @GetMapping("/doctorNombre/{doctorNombre}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorDoctorNombre(@PathVariable String doctorNombre){
        return ResponseEntity.ok(citaService.obtenerPorDoctorNombre(doctorNombre));
    }

    @GetMapping("/pacienteId/{pacienteId}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorPacienteId(@PathVariable Long pacienteId){
        return ResponseEntity.ok(citaService.obtenerPorPacienteId(pacienteId));
    }

    @GetMapping("/pacienteNombre/{pacienteNombre}")
    public ResponseEntity<List<CitaResponseDto>> obtenerPorPacienteNombre(@PathVariable String pacienteNombre){
        return ResponseEntity.ok(citaService.obtenerPorPacienteNombre(pacienteNombre));
    }

    @PostMapping("/crear")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DOCTOR') or hasRole('PACIENTE')")
    public ResponseEntity<CitaResponseDto> crearCita(@RequestBody @Valid CitaDto nuevoCita){
        return ResponseEntity.status(HttpStatus.CREATED).body(citaService.crearCita(nuevoCita));
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<CitaResponseDto> editarCita(@PathVariable Long id, @RequestBody @Valid CitaDto edicionCita){
        return ResponseEntity.ok(citaService.editarCita(id, edicionCita));
    }

    @PatchMapping("/cambioEstado/{id}")
    public ResponseEntity<CitaResponseDto> cambiarEstado(@PathVariable Long id, @RequestParam @Valid EstadoCita estado){
        return ResponseEntity.ok(citaService.cambiarEstado(id, estado));
    }

    @PatchMapping("/cancelarcita/{id}")
    public ResponseEntity<CitaResponseDto> cancelarCita(@PathVariable Long id){
        return ResponseEntity.ok(citaService.cancelarCita(id));
    }

    @DeleteMapping("/eliminar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminarCita(@PathVariable Long id){
        citaService.eliminarCita(id);
        return ResponseEntity.noContent().build();
    }
}
