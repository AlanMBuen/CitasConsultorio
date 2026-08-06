package com.citasconsultorio.backend.Services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.citasconsultorio.backend.Dtos.PacienteDto;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Paciente;
import com.citasconsultorio.backend.Models.Usuario;
import com.citasconsultorio.backend.Models.Enums.RolUsuario;
import com.citasconsultorio.backend.Repository.PacienteRepository;
import com.citasconsultorio.backend.Repository.UsuarioRepository;
import com.citasconsultorio.backend.ResponseDtos.PacienteResponseDto;
import com.citasconsultorio.backend.ResponseDtos.UsuarioResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PacienteService {
    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;

    public PacienteResponseDto convertirPacienteADTO (Paciente paciente){
        PacienteResponseDto dto = new PacienteResponseDto();
        dto.setId(paciente.getId());
        dto.setNombre(paciente.getNombre());
        dto.setApellidoPaterno(paciente.getApellidoPaterno());
        dto.setApellidoMaterno(paciente.getApellidoMaterno());
        dto.setTelefono(paciente.getTelefono());
        dto.setFechaNacimiento(paciente.getFechaNacimiento());

        if (paciente.getUsuario() != null){
            UsuarioResponseDto userDto = new UsuarioResponseDto();
            userDto.setId(paciente.getUsuario().getId());
            userDto.setEmail(paciente.getUsuario().getEmail());
            userDto.setRol(paciente.getUsuario().getRol());
            userDto.setVerificado(paciente.getUsuario().isVerificado());

            dto.setUsuario(userDto);
        }

        return dto;
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDto> obtenerTodos(){
        return pacienteRepository.findAll().stream().map(this::convertirPacienteADTO).toList();
    }

    @Transactional(readOnly = true)
    public PacienteResponseDto obtenerPorId(Long id){
        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+id));
        
        return convertirPacienteADTO(paciente);
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDto> obtenerPorNombre(String nombre){
        return pacienteRepository.findByNombreContainingIgnoreCase(nombre).stream().map(this::convertirPacienteADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDto> obtenerPorApellidoPaterno(String apellidoPaterno){
        return pacienteRepository.findByApellidoPaternoContainingIgnoreCase(apellidoPaterno).stream().map(this::convertirPacienteADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDto> obtenerPorFechaNacimiento(LocalDate fechaInicio, LocalDate fechaFin){
        return pacienteRepository.findByFechaNacimientoBetween(fechaInicio, fechaFin).stream().map(this::convertirPacienteADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDto> obtenerPorUsuarioId(Long usuarioId){
        return pacienteRepository.findByUsuarioId(usuarioId).stream().map(this::convertirPacienteADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDto> obtenerPorUsuarioNombre(String usuarioNombre){
        return pacienteRepository.findByUsuarioNombreContainingIgnoreCase(usuarioNombre).stream().map(this::convertirPacienteADTO).toList();
    }

    public PacienteResponseDto crearPaciente(PacienteDto nuevoPaciente){
        Usuario usuario = usuarioRepository.findById(nuevoPaciente.getUsuarioId())
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+nuevoPaciente.getUsuarioId()));
        
        usuario.setRol(RolUsuario.PACIENTE);

        Paciente paciente = new Paciente();
        paciente.setNombre(nuevoPaciente.getNombre());
        paciente.setApellidoPaterno(nuevoPaciente.getApellidoPaterno());
        paciente.setApellidoMaterno(nuevoPaciente.getApellidoMaterno());
        paciente.setTelefono(nuevoPaciente.getTelefono());
        paciente.setFechaNacimiento(nuevoPaciente.getFechaNacimiento());
        paciente.setUsuario(usuario);

        return convertirPacienteADTO(pacienteRepository.save(paciente));
    }

    public PacienteResponseDto editarPaciente(Long id, PacienteDto edicionPaciente){
        Usuario usuario = usuarioRepository.findById(edicionPaciente.getUsuarioId())
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+edicionPaciente.getUsuarioId()));
        
        usuario.setRol(RolUsuario.PACIENTE);

        Paciente paciente = pacienteRepository.findById(id).
            orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+id));
            
        paciente.setNombre(edicionPaciente.getNombre());
        paciente.setApellidoPaterno(edicionPaciente.getApellidoPaterno());
        paciente.setApellidoMaterno(edicionPaciente.getApellidoMaterno());
        paciente.setTelefono(edicionPaciente.getTelefono());
        paciente.setFechaNacimiento(edicionPaciente.getFechaNacimiento());
        paciente.setUsuario(usuario);

        return convertirPacienteADTO(pacienteRepository.save(paciente));
    }

    public void eliminarPaciente(Long id){
        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Paciente no encontrado con id:"+id));
        
        pacienteRepository.delete(paciente);
    }

    
}
