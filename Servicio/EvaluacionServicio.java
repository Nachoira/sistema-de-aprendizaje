package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Evaluacion;

import java.util.List;

public interface EvaluacionServicio {
    List<Evaluacion> findAll();
    Evaluacion findById(Long id);
    Evaluacion create(Evaluacion evaluacion);
    Evaluacion update(Long id,Evaluacion evaluacion);
    void delete(Long id);
}
