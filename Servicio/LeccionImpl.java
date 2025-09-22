package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Leccion;
import com.example.SistemaDeAprendizaje.Repositorio.LeccionRepositorio;
import com.example.SistemaDeAprendizaje.Repositorio.ModuloRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeccionImpl implements LeccionServicio{
    private final LeccionRepositorio leccionRepositorio;


    public LeccionImpl(LeccionRepositorio leccionRepositorio, ModuloRepositorio moduloRepositorio) {
        this.leccionRepositorio = leccionRepositorio;
    }

    @Override
    public List<Leccion> getallLeccion() {
        return leccionRepositorio.findAll();
    }

    @Override
    public Leccion crearLeccion(Leccion leccion) {
        return leccionRepositorio.save(leccion);
    }

    @Override
    public Leccion updateLeccion(Leccion leccion, String id) {
        leccionRepositorio.save(leccion);
        return leccion;
    }

    @Override
    public void deleteLeccion(String id) {
        leccionRepositorio.deleteById(id);

    }

    @Override
    public Optional<Leccion> getLeccionById(String id) {
        return Optional.empty();
    }
}
