package com.example.SistemaDeAprendizaje.Repositorio;

import com.example.SistemaDeAprendizaje.Modelo.Progreso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgresoRepositorio extends JpaRepository<Progreso,Long> {
}
