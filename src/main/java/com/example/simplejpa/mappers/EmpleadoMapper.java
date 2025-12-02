package com.example.simplejpa.mappers;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.simplejpa.dto.EmpleadoRequestDto;
import com.example.simplejpa.dto.EmpleadoResponseDto;
import com.example.simplejpa.entities.Empleado;

@Mapper(componentModel = "spring")
public interface EmpleadoMapper {

    Empleado toEntity(EmpleadoRequestDto dto);

    EmpleadoResponseDto toDto(Empleado entity);

    List<EmpleadoResponseDto> toDtoList(List<Empleado> list);

}
