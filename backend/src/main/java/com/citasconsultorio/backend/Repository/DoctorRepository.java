package com.citasconsultorio.backend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.citasconsultorio.backend.Models.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findByNombreContainingIgnoreCase(String nombre);
    List<Doctor> findByApellidoPaternoContainingIgnoreCase(String apellidoPaterno);
    List<Doctor> findByEspecialidadContainingIgnoreCase(String especialidad);
    List<Doctor> findByUsuarioId(Long usuarioId);
    List<Doctor> findByUsuarioNombreContainingIgnoreCase(String usuarioNombre);
}
