package com.example.SistemaDeAprendizaje.Repositorio;

import com.example.SistemaDeAprendizaje.Modelo.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepositorio extends JpaRepository<Curso,String> {
}
