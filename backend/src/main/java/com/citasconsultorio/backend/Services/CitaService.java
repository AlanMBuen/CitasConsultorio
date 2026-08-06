package com.citasconsultorio.backend.Services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.citasconsultorio.backend.Dtos.CitaDto;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Cita;
import com.citasconsultorio.backend.Models.Doctor;
import com.citasconsultorio.backend.Models.Paciente;
import com.citasconsultorio.backend.Models.Enums.EstadoCita;
import com.citasconsultorio.backend.Repository.CitaRepository;
import com.citasconsultorio.backend.Repository.DoctorRepository;
import com.citasconsultorio.backend.Repository.PacienteRepository;
import com.citasconsultorio.backend.ResponseDtos.CitaResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CitaService {
    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final PacienteService pacienteService;
    private final DoctorRepository doctorRepository;
    private final DoctorService doctorService;

    public CitaResponseDto convertirCitaADTO (Cita cita){
        CitaResponseDto dto = new CitaResponseDto();
        dto.setId(cita.getId());
        dto.setFecha(cita.getFecha());
        dto.setHoraInicio(cita.getHoraFin());
        dto.setHoraFin(cita.getHoraFin());
        dto.setEstado(cita.getEstado());
        dto.setPaciente(
            cita.getPaciente() != null
            ? pacienteService.convertirPacienteADTO(cita.getPaciente())
            : null
        );
        dto.setDoctor(
            cita.getDoctor() != null
            ? doctorService.convertirDoctorADTO(cita.getDoctor())
            : null
        );

        return dto;
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerTodos(){
        return citaRepository.findAll().stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public CitaResponseDto obtenerPorId(Long id){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrada con id: "+id));

        return convertirCitaADTO(cita);
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorFecha(LocalDate fechaInicio, LocalDate fechaFin){
        return citaRepository.findByFechaBetween(fechaInicio, fechaFin).stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorHoraInicio(LocalTime horaInicio, LocalTime horaFin){
        return citaRepository.findByHoraInicioBetween(horaInicio, horaFin).stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorEstado(EstadoCita estado){
        return citaRepository.findByEstado(estado).stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorDoctorId(Long doctorId){
        return citaRepository.findByDoctorId(doctorId).stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorDoctorNombre(String doctorNombre){
        return citaRepository.findByDoctorNombreContainingIgnoreCase(doctorNombre).stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorPacienteId(Long pacienteId){
        return citaRepository.findByPacienteId(pacienteId).stream().map(this::convertirCitaADTO).toList();
    }

    @Transactional(readOnly=true)
    public List<CitaResponseDto> obtenerPorPacienteNombre(String pacienteNombre){
        return citaRepository.findByPacienteNombreContainingIgnoreCase(pacienteNombre).stream().map(this::convertirCitaADTO).toList();
    }
    
    public CitaResponseDto crearCita(CitaDto nuevaCita){
        Cita cita = new Cita();
        cita.setFecha(nuevaCita.getFecha());
        cita.setHoraInicio(nuevaCita.getHoraInicio());
        // cita.setHoraFin("01:00");
        cita.setEstado(EstadoCita.PENDIENTE);

        if (nuevaCita.getPacienteId() != null) {
            Paciente paciente = pacienteRepository.findById(nuevaCita.getPacienteId())
                .orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+nuevaCita.getPacienteId()));

            cita.setPaciente(paciente);
        }

        if (nuevaCita.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(nuevaCita.getDoctorId())
                .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+nuevaCita.getDoctorId()));

            cita.setDoctor(doctor);
        }

        return convertirCitaADTO(citaRepository.save(cita));
    }

    public CitaResponseDto editarCita(Long id,CitaDto edicionCita){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrada con id: "+id));
        
            
        cita.setFecha(edicionCita.getFecha());
        cita.setHoraInicio(edicionCita.getHoraInicio());
        // cita.setHoraFin("01:00");
        cita.setEstado(EstadoCita.PENDIENTE);

        if (edicionCita.getPacienteId() != null) {
            Paciente paciente = pacienteRepository.findById(edicionCita.getPacienteId())
                .orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+edicionCita.getPacienteId()));

            cita.setPaciente(paciente);
        }

        if (edicionCita.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(edicionCita.getDoctorId())
                .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+edicionCita.getDoctorId()));

            cita.setDoctor(doctor);
        }

        return convertirCitaADTO(citaRepository.save(cita));
    }

    public void eliminarCita(Long id){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrada con id: "+id));

        citaRepository.delete(cita);
    }
}
