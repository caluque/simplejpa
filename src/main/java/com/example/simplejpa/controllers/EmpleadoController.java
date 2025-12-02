package com.example.simplejpa.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.simplejpa.dto.EmpleadoRequestDto;
import com.example.simplejpa.dto.EmpleadoResponseDto;
import com.example.simplejpa.services.EmpleadoService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping(value = "empleados")
@AllArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping
    public List<EmpleadoResponseDto> obtenerEmpleados() {
        return empleadoService.obtenerEmpleados();
    }

    @GetMapping("/{id}")
    public EmpleadoResponseDto obtenerEmpleadoPorId(@PathVariable int id) {
        return empleadoService.obtenerEmpleadoPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpleadoResponseDto agregarEmpleado(@Valid @RequestBody EmpleadoRequestDto dto) {
        return empleadoService.agregarEmpleado(dto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void actualizarEmpleado(
            @PathVariable int id,
            @Valid @RequestBody EmpleadoRequestDto dto) {
        empleadoService.actualizarEmpleado(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarEmpleadoPorId(@PathVariable int id) {
        empleadoService.eliminarEmpleadoPorId(id);
    }

}
