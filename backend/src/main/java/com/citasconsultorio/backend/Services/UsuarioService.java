package com.citasconsultorio.backend.Services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.citasconsultorio.backend.Dtos.UsuarioDto;
import com.citasconsultorio.backend.Exceptions.RecursoDuplicadoException;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Doctor;
import com.citasconsultorio.backend.Models.Paciente;
import com.citasconsultorio.backend.Models.Usuario;
import com.citasconsultorio.backend.Models.Enums.RolUsuario;
import com.citasconsultorio.backend.Repository.DoctorRepository;
import com.citasconsultorio.backend.Repository.PacienteRepository;
import com.citasconsultorio.backend.Repository.UsuarioRepository;
import com.citasconsultorio.backend.ResponseDtos.DoctorResponseDto;
import com.citasconsultorio.backend.ResponseDtos.PacienteResponseDto;
import com.citasconsultorio.backend.ResponseDtos.UsuarioResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final DoctorRepository doctorRepository;

    public UsuarioResponseDto convertirUsuarioADTO(Usuario usuario){
        UsuarioResponseDto dto = new UsuarioResponseDto();
        dto.setId(usuario.getId());
        dto.setEmail(usuario.getEmail());
        dto.setRol(usuario.getRol());
        dto.setVerificado(usuario.isVerificado());

        if (usuario.getPaciente() != null) {
            PacienteResponseDto pacDto = new PacienteResponseDto();
            pacDto.setId(usuario.getPaciente().getId());
            pacDto.setNombre(usuario.getPaciente().getNombre());
            pacDto.setApellidoPaterno(usuario.getPaciente().getApellidoPaterno());
            pacDto.setApellidoMaterno(usuario.getPaciente().getApellidoMaterno());
            pacDto.setTelefono(usuario.getPaciente().getTelefono());
            pacDto.setFechaNacimiento(usuario.getPaciente().getFechaNacimiento());

            dto.setPaciente(pacDto);
        }

        if (usuario.getDoctor() != null) {
            DoctorResponseDto docDto = new DoctorResponseDto();
            docDto.setId(usuario.getDoctor().getId());
            docDto.setNombre(usuario.getDoctor().getNombre());
            docDto.setApellidoPaterno(usuario.getDoctor().getApellidoPaterno());
            docDto.setApellidoMaterno(usuario.getDoctor().getApellidoMaterno());
            docDto.setEspecialidad(usuario.getDoctor().getEspecialidad());
            docDto.setTelefono(usuario.getDoctor().getTelefono());

            dto.setDoctor(docDto);
        }

        return dto;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> obtenerTodos(){
        return usuarioRepository.findAll().stream().map(this::convertirUsuarioADTO).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDto obtenerPorId(Long id){
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+id));
        
        return convertirUsuarioADTO(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> obtenerPorCorreo(String correo){
        return usuarioRepository.findByEmailContainingIgnoreCase(correo).stream().map(this::convertirUsuarioADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> obtenerPorRol(RolUsuario rol){
        return usuarioRepository.findByRol(rol).stream().map(this::convertirUsuarioADTO).toList();
    }
    
    public UsuarioResponseDto crearUsuario(UsuarioDto nuevoUsuario){
        Usuario usuario = new Usuario();

        if (usuarioRepository.existsByEmailIgnoreCase(nuevoUsuario.getEmail())) {
            throw new RecursoDuplicadoException("Ya existe un usuario con email "+nuevoUsuario.getEmail());
        }

        usuario.setEmail(nuevoUsuario.getEmail());
        usuario.setPassword(nuevoUsuario.getPassword());
        usuario.setRol(nuevoUsuario.getRol());
        usuario.setVerificado(nuevoUsuario.isVerificado());
        
        if (nuevoUsuario.getPacienteId() != null) {
            Paciente paciente = pacienteRepository.findById(nuevoUsuario.getPacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Paciente no encontrado con id:"+nuevoUsuario.getPacienteId()));
                
            usuario.setPaciente(paciente);
            paciente.setUsuario(usuario); 
        }

        if (nuevoUsuario.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(nuevoUsuario.getDoctorId())
                .orElseThrow(()-> new RecursoNoEncontradoException("Doctor no encontrado con id:"+nuevoUsuario.getDoctorId()));

            usuario.setDoctor(doctor);
            doctor.setUsuario(usuario);
        }

        return convertirUsuarioADTO(usuarioRepository.save(usuario));
    }

    public UsuarioResponseDto editarUsuario(Long id,UsuarioDto edicionUsuario){
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+id));

        if (usuarioRepository.existsByEmailIgnoreCase(edicionUsuario.getEmail())) {
            throw new RecursoDuplicadoException("Ya existe un usuario con email "+edicionUsuario.getEmail());
        }

        usuario.setEmail(edicionUsuario.getEmail());
        usuario.setPassword(edicionUsuario.getPassword());
        usuario.setRol(edicionUsuario.getRol());
        usuario.setVerificado(edicionUsuario.isVerificado());
        
        if (edicionUsuario.getPacienteId() != null) {
            Paciente paciente = pacienteRepository.findById(edicionUsuario.getPacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Paciente no encontrado con id:"+edicionUsuario.getPacienteId()));
                
            usuario.setPaciente(paciente);
            paciente.setUsuario(usuario); 
        }

        if (edicionUsuario.getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(edicionUsuario.getDoctorId())
                .orElseThrow(()-> new RecursoNoEncontradoException("Doctor no encontrado con id:"+edicionUsuario.getDoctorId()));

            usuario.setDoctor(doctor);
            doctor.setUsuario(usuario);
        }

        return convertirUsuarioADTO(usuarioRepository.save(usuario));
    
    }

    public void eliminarUsuario(Long id){
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+id));
        
        usuarioRepository.delete(usuario);
    }
}
