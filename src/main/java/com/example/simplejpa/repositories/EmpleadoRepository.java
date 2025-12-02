package com.example.simplejpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.simplejpa.entities.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    boolean existsByNombre(String nombre);

    Empleado findById(int id);

}
