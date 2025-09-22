package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Leccion;

import java.util.List;
import java.util.Optional;

public interface LeccionServicio {
    List<Leccion> getallLeccion();
    Leccion crearLeccion (Leccion leccion);
    Leccion updateLeccion(Leccion leccion,String id);
    void deleteLeccion(String id);
    Optional<Leccion> getLeccionById(String id);
}
