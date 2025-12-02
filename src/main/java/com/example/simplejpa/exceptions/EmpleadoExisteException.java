package com.example.simplejpa.exceptions;

public class EmpleadoExisteException extends RuntimeException{

    public EmpleadoExisteException(String nombre) {
        super("El empleado con nombre " + nombre + " ya existe");
    }

}
