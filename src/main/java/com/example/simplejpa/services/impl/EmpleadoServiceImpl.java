package com.example.simplejpa.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.simplejpa.dto.EmpleadoRequestDto;
import com.example.simplejpa.dto.EmpleadoResponseDto;
import com.example.simplejpa.entities.Empleado;
import com.example.simplejpa.exceptions.EmpleadoExisteException;
import com.example.simplejpa.exceptions.EmpleadoNoExisteException;
import com.example.simplejpa.mappers.EmpleadoMapper;
import com.example.simplejpa.repositories.EmpleadoRepository;
import com.example.simplejpa.services.EmpleadoService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final EmpleadoMapper empleadoMapper;

    @Override
    public List<EmpleadoResponseDto> obtenerEmpleados() {
        List<Empleado> list = empleadoRepository.findAll();

        return empleadoMapper.toDtoList(list);
    }

    @Override
    public EmpleadoResponseDto obtenerEmpleadoPorId(int id) {
        Empleado empleado = empleadoRepository.findById(id);

        if(empleado == null) {
            throw new EmpleadoNoExisteException(id);
        }

        return empleadoMapper.toDto(empleado);
    }

    @Override
    public EmpleadoResponseDto agregarEmpleado(EmpleadoRequestDto dto) {
        if(empleadoRepository.existsByNombre(dto.getNombre())) {
            throw new EmpleadoExisteException(dto.getNombre());
        }

        Empleado empleado = empleadoMapper.toEntity(dto);
        Empleado empleadoNuevo = empleadoRepository.save(empleado);
        
        return empleadoMapper.toDto(empleadoNuevo);
    }

    @Override
    public void actualizarEmpleado(int id, EmpleadoRequestDto dto) {
        if(!empleadoRepository.existsById(id)) {
            throw new EmpleadoNoExisteException(id);
        }

        Empleado empleado = empleadoMapper.toEntity(dto);
        empleado.setId(id);

        empleadoRepository.save(empleado);
    }

    @Override
    public void eliminarEmpleadoPorId(int id) {
        if(!empleadoRepository.existsById(id)) {
            throw new EmpleadoNoExisteException(id);
        }

        empleadoRepository.deleteById(id);
    }

}
