package com.example.simplejpa.services;

import java.util.List;

import com.example.simplejpa.dto.EmpleadoRequestDto;
import com.example.simplejpa.dto.EmpleadoResponseDto;

public interface EmpleadoService {

    List<EmpleadoResponseDto> obtenerEmpleados();
    EmpleadoResponseDto obtenerEmpleadoPorId(int id);
    EmpleadoResponseDto agregarEmpleado(EmpleadoRequestDto dto);
    void actualizarEmpleado(int id, EmpleadoRequestDto dto);
    void eliminarEmpleadoPorId(int id);

}
