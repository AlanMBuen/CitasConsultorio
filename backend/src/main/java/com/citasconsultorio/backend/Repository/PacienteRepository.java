package com.citasconsultorio.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.citasconsultorio.backend.Models.Paciente;
import java.util.List;
import java.time.LocalDate;



public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    List<Paciente> findByNombreContainingIgnoreCase(String nombre);
    List<Paciente> findByApellidoPaternoContainingIgnoreCase(String apellidoPaterno);
    List<Paciente> findByFechaNacimientoBetween(LocalDate fechaInicio, LocalDate fechaFin);
    List<Paciente> findByUsuarioId(Long usuarioId);
    List<Paciente> findByUsuarioNombreContainingIgnoreCase(String usuarioNombre);
}
