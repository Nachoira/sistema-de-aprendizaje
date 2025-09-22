package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Leccion;
import com.example.SistemaDeAprendizaje.Modelo.Modulo;

import java.util.List;
import java.util.Optional;

public interface ModuloServicio {
    List<Modulo> getallModulo();
    Modulo crearModulo(Modulo modulo);
    Optional<Modulo> getModuloById(String id);
    Modulo updateModulo(String id, Modulo modulo);
    void deleteModulo(String id);
}
