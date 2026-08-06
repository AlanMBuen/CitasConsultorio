package com.citasconsultorio.backend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.citasconsultorio.backend.Models.HorarioDoctor;
import com.citasconsultorio.backend.Models.Enums.DiasSemanaHorario;
import java.time.LocalTime;


public interface HorarioDoctorRepository extends JpaRepository<HorarioDoctor, Long>{
    List<HorarioDoctor> findByDoctorIdAndDia(Long doctorId, DiasSemanaHorario dia);
    boolean existsByDoctorIdAndHoraInicioAndDia (Long doctorId, LocalTime horaInicio, DiasSemanaHorario dia);
    List<HorarioDoctor> findByDia(DiasSemanaHorario dia);
    List<HorarioDoctor> findByHoraInicioBetween(LocalTime horaInicio, LocalTime horaFin);
    List<HorarioDoctor> findByDoctorId(Long doctorId);
    List<HorarioDoctor> findByDoctorNombreContainingIgnoreCase(String doctorNombre);
}
