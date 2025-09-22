package com.example.SistemaDeAprendizaje.Repositorio;

import com.example.SistemaDeAprendizaje.Modelo.Leccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeccionRepositorio extends JpaRepository<Leccion,String> {
}
