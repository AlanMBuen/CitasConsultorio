package com.citasconsultorio.backend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.citasconsultorio.backend.Models.Cita;
import java.time.LocalDate;
import java.time.LocalTime;
import com.citasconsultorio.backend.Models.Enums.EstadoCita;

public interface CitaRepository extends JpaRepository<Cita, Long>{
    List<Cita> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);
    List<Cita> findByDoctorIdAndFechaAndEstadoNot(Long doctorId, LocalDate fecha, EstadoCita estado);
    List<Cita> findByHoraInicioBetween(LocalTime horaInicio, LocalTime horaFin);
    List<Cita> findByEstado(EstadoCita estado);
    List<Cita> findByDoctorId(Long doctorId);
    List<Cita> findByDoctorNombreContainingIgnoreCase(String doctorNombre);
    List<Cita> findByPacienteId(Long pacienteId);
    List<Cita> findByPacienteNombreContainingIgnoreCase(String pacienteNombre);
}
