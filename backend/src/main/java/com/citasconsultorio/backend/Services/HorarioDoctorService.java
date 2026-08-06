package com.citasconsultorio.backend.Services;

import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.citasconsultorio.backend.Dtos.HorarioDoctorDto;
import com.citasconsultorio.backend.Exceptions.RecursoDuplicadoException;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Doctor;
import com.citasconsultorio.backend.Models.HorarioDoctor;
import com.citasconsultorio.backend.Models.Enums.DiasSemanaHorario;
import com.citasconsultorio.backend.Repository.DoctorRepository;
import com.citasconsultorio.backend.Repository.HorarioDoctorRepository;
import com.citasconsultorio.backend.ResponseDtos.HorarioDoctorResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HorarioDoctorService {
    private final HorarioDoctorRepository horarioDoctorRepository;
    private final DoctorRepository doctorRepository;
    private final DoctorService doctorService;

    public HorarioDoctorResponseDto convertirHorarioDoctorADTO (HorarioDoctor horario){
        HorarioDoctorResponseDto dto = new HorarioDoctorResponseDto();
        dto.setId(horario.getId());
        dto.setDia(horario.getDia());
        dto.setHoraInicio(horario.getHoraInicio());
        dto.setHoraFin(horario.getHoraFin());

        dto.setDoctor(
            horario.getDoctor() != null
            ? doctorService.convertirDoctorADTO(horario.getDoctor())
            : null
        );

        return dto;
    }

    @Transactional(readOnly = true)
    public List<HorarioDoctorResponseDto> obtenerTodos(){
        return horarioDoctorRepository.findAll().stream().map(this::convertirHorarioDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public HorarioDoctorResponseDto obtenerPorId(Long id){
        HorarioDoctor horario = horarioDoctorRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Horario no encontrado con id:"+id));
        
        return convertirHorarioDoctorADTO(horario);
    }

    @Transactional(readOnly = true)
    public List<HorarioDoctorResponseDto> obtenerPorDia(DiasSemanaHorario dia){
        return horarioDoctorRepository.findByDia(dia).stream().map(this::convertirHorarioDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<HorarioDoctorResponseDto> obtenerPorHoraInicio(LocalTime horaInicio, LocalTime horaFin){
        return horarioDoctorRepository.findByHoraInicioBetween(horaInicio, horaFin).stream().map(this::convertirHorarioDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<HorarioDoctorResponseDto> obtenerPorDoctorId(Long doctorId){
        return horarioDoctorRepository.findByDoctorId(doctorId).stream().map(this::convertirHorarioDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<HorarioDoctorResponseDto> obtenerPorDoctorNombre(String doctorNombre){
        return horarioDoctorRepository.findByDoctorNombreContainingIgnoreCase(doctorNombre).stream().map(this::convertirHorarioDoctorADTO).toList();
    }

    public HorarioDoctorResponseDto crearHorario (HorarioDoctorDto nuevoHorario){
        if (horarioDoctorRepository.existsByDoctorIdAndHoraInicioAndDia(nuevoHorario.getDoctorId(), nuevoHorario.getHoraInicio(), nuevoHorario.getDia())) {
            throw new RecursoDuplicadoException("Ya existe un horario a esta hora del Doctor con id:"+nuevoHorario.getDoctorId());
        }

        HorarioDoctor horario = new HorarioDoctor();

        horario.setDia(nuevoHorario.getDia());
        horario.setHoraInicio(nuevoHorario.getHoraInicio());
        horario.setHoraFin(nuevoHorario.getHoraFin());

        if (nuevoHorario.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(nuevoHorario.getDoctorId())
                .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+nuevoHorario.getDoctorId())); 

            horario.setDoctor(doctor);
        }

        return convertirHorarioDoctorADTO(horarioDoctorRepository.save(horario));
    }

    public HorarioDoctorResponseDto editarHorario (Long id, HorarioDoctorDto edicionHorario){
        if (horarioDoctorRepository.existsByDoctorIdAndHoraInicioAndDia(edicionHorario.getDoctorId(), edicionHorario.getHoraInicio(), edicionHorario.getDia())) {
            throw new RecursoDuplicadoException("Ya existe un horario a esta hora del Doctor con id:"+edicionHorario.getDoctorId());
        }

        HorarioDoctor horario = horarioDoctorRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Horario no encontrado con id:"+id));

        horario.setDia(edicionHorario.getDia());
        horario.setHoraInicio(edicionHorario.getHoraInicio());
        horario.setHoraFin(edicionHorario.getHoraFin());

        if (edicionHorario.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(edicionHorario.getDoctorId())
                .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+edicionHorario.getDoctorId())); 

            horario.setDoctor(doctor);
        }

        return convertirHorarioDoctorADTO(horarioDoctorRepository.save(horario));
    }

    public void eliminarHorario(Long id){
        HorarioDoctor horario = horarioDoctorRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Horario no encontrado con id:"+id));
        
        horarioDoctorRepository.delete(horario);
    }

}
