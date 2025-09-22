package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Evaluacion;
import com.example.SistemaDeAprendizaje.Repositorio.EvaluacionRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionImpl implements EvaluacionServicio {
    private final EvaluacionRepositorio evaluacionRepositorio;

    public EvaluacionImpl(EvaluacionRepositorio evaluacionRepositorio) {
        this.evaluacionRepositorio = evaluacionRepositorio;
    }

    @Override
    public List<Evaluacion> findAll() {
        return evaluacionRepositorio.findAll();
    }

    @Override
    public Evaluacion findById(Long id) {
        return evaluacionRepositorio.findById(id).orElseThrow(() -> new RuntimeException("No encontrada" + id)) ;
    }

    @Override
    public Evaluacion create(Evaluacion evaluacion) {
        return evaluacionRepositorio.save(evaluacion);
    }

    @Override
    public Evaluacion update(Long id, Evaluacion evaluacion) {
        evaluacion.setUsuario(evaluacion.getUsuario());
        evaluacion.setLeccion(evaluacion.getLeccion());
        evaluacion.setNota(evaluacion.getNota());
        evaluacion.setFechaEvaluacion(evaluacion.getFechaEvaluacion());
        evaluacion.setObservacion(evaluacion.getObservacion());
        return evaluacionRepositorio.save(evaluacion);
    }

    @Override
    public void delete(Long id) {
    }
}

