package com.citasconsultorio.backend.Services;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.citasconsultorio.backend.Dtos.CitaDto;
import com.citasconsultorio.backend.Exceptions.AccesoDenegadoException;
import com.citasconsultorio.backend.Exceptions.NoCumpleCondicionException;
import com.citasconsultorio.backend.Exceptions.RecursoDuplicadoException;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Cita;
import com.citasconsultorio.backend.Models.Doctor;
import com.citasconsultorio.backend.Models.HorarioDoctor;
import com.citasconsultorio.backend.Models.Paciente;
import com.citasconsultorio.backend.Models.Enums.DiasSemanaHorario;
import com.citasconsultorio.backend.Models.Enums.EstadoCita;
import com.citasconsultorio.backend.Repository.CitaRepository;
import com.citasconsultorio.backend.Repository.DoctorRepository;
import com.citasconsultorio.backend.Repository.HorarioDoctorRepository;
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
    private final HorarioDoctorRepository horarioDoctorRepository;

    public CitaResponseDto convertirCitaADTO (Cita cita){
        CitaResponseDto dto = new CitaResponseDto();
        dto.setId(cita.getId());
        dto.setFecha(cita.getFecha());
        dto.setHoraInicio(cita.getHoraInicio());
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

    private DiasSemanaHorario convertirDia (DayOfWeek dia){
        return switch (dia){
            case MONDAY -> DiasSemanaHorario.LUNES;
            case TUESDAY -> DiasSemanaHorario.MARTES;
            case WEDNESDAY -> DiasSemanaHorario.MIERCOLES;
            case THURSDAY -> DiasSemanaHorario.JUEVES;
            case FRIDAY -> DiasSemanaHorario.VIERNES;
            case SATURDAY -> DiasSemanaHorario.SABADO;
            case SUNDAY -> DiasSemanaHorario.DOMINGO;
        };
    }
    
    public CitaResponseDto crearCita(CitaDto nuevaCita){
        
        Paciente paciente = pacienteRepository.findById(nuevaCita.getPacienteId())
            .orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+nuevaCita.getPacienteId()));

        Doctor doctor = doctorRepository.findById(nuevaCita.getDoctorId())
            .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+nuevaCita.getDoctorId()));

        //Calculo de hora fin antes de validar
        LocalTime horaFin = nuevaCita.getHoraInicio().plusMinutes(30);

        //Obtener dia de la semana
        DiasSemanaHorario diaSemana = convertirDia(nuevaCita.getFecha().getDayOfWeek());

        //Validar que el doctor atiendo ese dia y rango de horas
        List<HorarioDoctor> horarios = horarioDoctorRepository.findByDoctorIdAndDia(doctor.getId(), diaSemana);

        boolean dentroDeHorario = horarios.stream().anyMatch( h -> 
            !nuevaCita.getHoraInicio().isBefore(h.getHoraInicio()) &&
            !horaFin.isAfter(h.getHoraFin())
        );

        if (!dentroDeHorario) {
            throw new RecursoNoEncontradoException("El doctor no atiende en ese horario");
        }

        //Validar que no exista solapamiento con otra cita
        List<Cita> citasDelDia = citaRepository.findByDoctorIdAndFechaAndEstadoNot(doctor.getId(), nuevaCita.getFecha(), EstadoCita.CANCELADA);
        boolean seSolapan = citasDelDia.stream().anyMatch( c -> 
            nuevaCita.getHoraInicio().isBefore(c.getHoraFin()) &&
            horaFin.isAfter(c.getHoraInicio())
        );

        if (seSolapan) {
            throw new RecursoDuplicadoException("Ese horario ya esta ocupado");
        }


        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setDoctor(doctor);
        cita.setFecha(nuevaCita.getFecha());
        cita.setHoraInicio(nuevaCita.getHoraInicio());
        cita.setHoraFin(horaFin);
        cita.setEstado(EstadoCita.PENDIENTE);

        return convertirCitaADTO(citaRepository.save(cita));
    }

    public CitaResponseDto editarCita(Long id,CitaDto edicionCita){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrada con id: "+id));

        Paciente paciente = pacienteRepository.findById(edicionCita.getPacienteId())
            .orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+edicionCita.getPacienteId()));

        Doctor doctor = doctorRepository.findById(edicionCita.getDoctorId())
            .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+edicionCita.getDoctorId()));

        LocalTime horaFin = edicionCita.getHoraInicio().plusMinutes(30);

        DiasSemanaHorario diaSemana = convertirDia(edicionCita.getFecha().getDayOfWeek());
        
        List<HorarioDoctor> horarios = horarioDoctorRepository.findByDoctorIdAndDia(doctor.getId(), diaSemana);
        boolean dentroDeHorario = horarios.stream().anyMatch(h->
            !edicionCita.getHoraInicio().isBefore(h.getHoraInicio()) &&
            !horaFin.isAfter(h.getHoraFin())
        );
        if (!dentroDeHorario) {
            throw new RecursoNoEncontradoException("El doctor no trabaja en este horario");
        }

        List<Cita> citasDisponibles = citaRepository.findByDoctorIdAndFechaAndEstadoNot(doctor.getId(), edicionCita.getFecha(), EstadoCita.CANCELADA);

        boolean seSolapan = citasDisponibles.stream().anyMatch(c->
            !id.equals(c.getId()) &&
            edicionCita.getHoraInicio().isBefore(c.getHoraFin()) &&
            horaFin.isAfter(c.getHoraInicio()) 
        );
            
        if (seSolapan) {
            throw new RecursoDuplicadoException("Este horario ya esta ocupado");
        }

            
        cita.setPaciente(paciente);
        cita.setDoctor(doctor);
        cita.setFecha(edicionCita.getFecha());
        cita.setHoraInicio(edicionCita.getHoraInicio());
        cita.setHoraFin(horaFin);

        return convertirCitaADTO(citaRepository.save(cita));
    }

    public CitaResponseDto cambiarEstado(Long id, EstadoCita estado){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrado con id:"+id));

        String emailAutenticado = SecurityContextHolder.getContext().getAuthentication().getName();

        if (!cita.getDoctor().getUsuario().getEmail().equals(emailAutenticado)) {
            throw new AccesoDenegadoException("No puedes modificar citas de otro doctor");
        }

        cita.setEstado(estado);
        return convertirCitaADTO(citaRepository.save(cita));
    }

    public CitaResponseDto cancelarCita(Long id){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrada con id: "+id));
        
        String emailAutenticado = SecurityContextHolder.getContext().getAuthentication().getName();

        boolean esDoctorCreador = cita.getDoctor().getUsuario().getEmail().equals(emailAutenticado);
        boolean esPacienteCreador = cita.getPaciente().getUsuario().getEmail().equals(emailAutenticado);
        boolean esAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities()
            .stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        boolean tieneAcceso = esDoctorCreador || esPacienteCreador || esAdmin;

        if (!tieneAcceso) {
            throw new AccesoDenegadoException("No puedes cancelar esta cita");
        }

        LocalDateTime fechaHoraCita = cita.getFecha().atTime(cita.getHoraInicio());

        if (LocalDateTime.now().isAfter(fechaHoraCita.minusHours(24))) {
            throw new NoCumpleCondicionException("No puedes cancelar una cita con menos de 24 horas de anticipacion");
        }

        cita.setEstado(EstadoCita.CANCELADA);
        return convertirCitaADTO(citaRepository.save(cita));
    }

    public void eliminarCita(Long id){
        Cita cita = citaRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Cita no encontrada con id: "+id));

        citaRepository.delete(cita);
    }
}
