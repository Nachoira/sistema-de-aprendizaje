package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoServicio {
    List<Curso> getallCurso();
    Curso crearCurso(Curso curso);
    Optional<Curso> getCursoById(String id);
    Curso updateCurso(Curso curso, String id);
    void deleteCurso(Curso curso,String id);

}