package com.example.simplejpa.exceptions;

public class EmpleadoNoExisteException extends RuntimeException{

    public EmpleadoNoExisteException(int id) {
        super("El empleado con id " + id + " no existe");
    }

}
