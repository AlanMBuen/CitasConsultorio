package com.citasconsultorio.backend.Services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.citasconsultorio.backend.Dtos.DoctorDto;
import com.citasconsultorio.backend.Exceptions.RecursoNoEncontradoException;
import com.citasconsultorio.backend.Models.Doctor;
import com.citasconsultorio.backend.Models.Usuario;
import com.citasconsultorio.backend.Models.Enums.RolUsuario;
import com.citasconsultorio.backend.Repository.DoctorRepository;
import com.citasconsultorio.backend.Repository.UsuarioRepository;
import com.citasconsultorio.backend.ResponseDtos.DoctorResponseDto;
import com.citasconsultorio.backend.ResponseDtos.UsuarioResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final UsuarioRepository usuarioRepository;

    public DoctorResponseDto convertirDoctorADTO(Doctor doctor){
        DoctorResponseDto dto = new DoctorResponseDto();
        dto.setId(doctor.getId());
        dto.setNombre(doctor.getNombre());
        dto.setApellidoPaterno(doctor.getApellidoPaterno());
        dto.setApellidoMaterno(doctor.getApellidoMaterno());
        dto.setEspecialidad(doctor.getEspecialidad());
        dto.setTelefono(doctor.getTelefono());

        if(doctor.getUsuario() != null){
            UsuarioResponseDto userDto = new UsuarioResponseDto();
            userDto.setId(doctor.getUsuario().getId());
            userDto.setEmail(doctor.getUsuario().getEmail());
            userDto.setRol(doctor.getUsuario().getRol());
            userDto.setVerificado(doctor.getUsuario().isVerificado());

            dto.setUsuario(userDto);
        }

        return dto;
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDto> obtenerTodos(){
        return doctorRepository.findAll().stream().map(this::convertirDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponseDto obtenerPorId(Long id){
        Doctor doctor = doctorRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+id));

        return convertirDoctorADTO(doctor);
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDto> obtenerPorNombre(String nombre){
        return doctorRepository.findByNombreContainingIgnoreCase(nombre).stream().map(this::convertirDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDto> obtenerPorApellidoPatreno(String apellidoPaterno){
        return doctorRepository.findByApellidoPaternoContainingIgnoreCase(apellidoPaterno).stream().map(this::convertirDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDto> obtenerPorEspecialidad(String especialidad){
        return doctorRepository.findByEspecialidadContainingIgnoreCase(especialidad).stream().map(this::convertirDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDto> obtenerPorUsuarioId(Long usuarioId){
        return doctorRepository.findByUsuarioId(usuarioId).stream().map(this::convertirDoctorADTO).toList();
    }

    @Transactional(readOnly = true)
    public List<DoctorResponseDto> obtenerPorUsuarioNombre(String usuarioNombre){
        return doctorRepository.findByUsuarioNombreContainingIgnoreCase(usuarioNombre).stream().map(this::convertirDoctorADTO).toList();
    }

    public DoctorResponseDto crearDoctor(DoctorDto nuevoDoctor){
        Usuario usuario = usuarioRepository.findById(nuevoDoctor.getUsuarioId())
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+nuevoDoctor.getUsuarioId()));
        
        usuario.setRol(RolUsuario.DOCTOR);

        Doctor doctor = new Doctor();
        doctor.setNombre(nuevoDoctor.getNombre());
        doctor.setApellidoPaterno(nuevoDoctor.getApellidoPaterno());
        doctor.setApellidoMaterno(nuevoDoctor.getApellidoMaterno());
        doctor.setEspecialidad(nuevoDoctor.getEspecialidad());
        doctor.setTelefono(nuevoDoctor.getTelefono());
        doctor.setUsuario(usuario);

        return convertirDoctorADTO(doctorRepository.save(doctor));
    }

    public DoctorResponseDto editarDoctor(Long id, DoctorDto edicionDoctor){
        Usuario usuario = usuarioRepository.findById(edicionDoctor.getUsuarioId())
            .orElseThrow(()->new RecursoNoEncontradoException("Usuario no encontrado con id:"+edicionDoctor.getUsuarioId()));
        
        usuario.setRol(RolUsuario.DOCTOR);

        Doctor doctor = doctorRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+id));
        
        doctor.setNombre(edicionDoctor.getNombre());
        doctor.setApellidoPaterno(edicionDoctor.getApellidoPaterno());
        doctor.setApellidoMaterno(edicionDoctor.getApellidoMaterno());
        doctor.setEspecialidad(edicionDoctor.getEspecialidad());
        doctor.setTelefono(edicionDoctor.getTelefono());
        doctor.setUsuario(usuario);

        return convertirDoctorADTO(doctorRepository.save(doctor));
    }

    public void eliminarDoctor(Long id){
        Doctor doctor = doctorRepository.findById(id)
            .orElseThrow(()->new RecursoNoEncontradoException("Doctor no encontrado con id:"+id));

        doctorRepository.delete(doctor);
    }
}
