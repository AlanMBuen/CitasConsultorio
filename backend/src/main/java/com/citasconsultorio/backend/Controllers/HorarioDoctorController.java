package com.citasconsultorio.backend.Controllers;

import java.time.LocalTime;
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

import com.citasconsultorio.backend.Dtos.HorarioDoctorDto;
import com.citasconsultorio.backend.Models.Enums.DiasSemanaHorario;
import com.citasconsultorio.backend.ResponseDtos.HorarioDoctorResponseDto;
import com.citasconsultorio.backend.Services.HorarioDoctorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/horariosdoctor")
@CrossOrigin(origins = "http://localhost:4200")
public class HorarioDoctorController {
    private final HorarioDoctorService horarioDoctorService;

    @GetMapping()
    public ResponseEntity<List<HorarioDoctorResponseDto>> obtenerTodos(){
        return ResponseEntity.ok(horarioDoctorService.obtenerTodos());
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<HorarioDoctorResponseDto> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(horarioDoctorService.obtenerPorId(id));
    }

    @GetMapping("/dia/{dia}")
    public ResponseEntity<List<HorarioDoctorResponseDto>> obtenerPorDia(@PathVariable DiasSemanaHorario dia){
        return ResponseEntity.ok(horarioDoctorService.obtenerPorDia(dia));
    }

    @GetMapping("/horaInicio/{horaInicio}/{horaFin}")
    public ResponseEntity<List<HorarioDoctorResponseDto>> obtenerPorHoraInicio(@PathVariable LocalTime horaInicio, @PathVariable LocalTime horaFin){
        return ResponseEntity.ok(horarioDoctorService.obtenerPorHoraInicio(horaInicio, horaFin));
    }

    @GetMapping("/doctorId/{doctorId}")
    public ResponseEntity<List<HorarioDoctorResponseDto>> obtenerPorDoctorId(@PathVariable Long doctorId){
        return ResponseEntity.ok(horarioDoctorService.obtenerPorDoctorId(doctorId));
    }

    @GetMapping("/doctorNombre/{doctorNombre}")
    public ResponseEntity<List<HorarioDoctorResponseDto>> obtenerPorDoctorNombre(@PathVariable String doctorNombre){
        return ResponseEntity.ok(horarioDoctorService.obtenerPorDoctorNombre(doctorNombre));
    }

    @PostMapping("/crear")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DOCTOR')")
    public ResponseEntity<HorarioDoctorResponseDto> crearHorario(@RequestBody @Valid HorarioDoctorDto nuevoHorario){
        return ResponseEntity.status(HttpStatus.CREATED).body(horarioDoctorService.crearHorario(nuevoHorario));
    }

    @PutMapping("/editar/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DOCTOR')")
    public ResponseEntity<HorarioDoctorResponseDto> editarHorario(@PathVariable Long id, @RequestBody @Valid HorarioDoctorDto edicionHorario){
        return ResponseEntity.ok(horarioDoctorService.editarHorario(id, edicionHorario));
    }

    @DeleteMapping("/eliminar/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DOCTOR')")
    public ResponseEntity<Void> eliminarHorario(@PathVariable Long id){
        horarioDoctorService.eliminarHorario(id);
        return ResponseEntity.noContent().build();
    }
}
