package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Progreso;

import java.util.List;

public interface ProgresoServicio {
    List<Progreso> findAll();
    Progreso findById(Long id);
    Progreso create(Progreso progreso);
    Progreso update(Long id, Progreso progreso);
    void delete(Long id);
}
