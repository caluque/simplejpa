package com.example.simplejpa.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmpleadoRequestDto {

    @NotNull(message = "El campo nombre no debe ser nulo")
    @NotBlank(message = "El campo nombre no debe estar vacio")
    @Size(max = 50, message = "El campo nombre no debe tener mas de 50 caracteres")
    private String nombre;

    @NotNull(message = "El campo puesto no debe ser nulo")
    @NotBlank(message = "El campo puesto no debe estar vacio")
    @Size(max = 50, message = "El campo puesto no debe tener mas de 50 caracteres")
    private String puesto;

}
