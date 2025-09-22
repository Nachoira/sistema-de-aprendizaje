package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Leccion;
import com.example.SistemaDeAprendizaje.Modelo.Modulo;
import com.example.SistemaDeAprendizaje.Repositorio.LeccionRepositorio;
import com.example.SistemaDeAprendizaje.Repositorio.ModuloRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModuloImpl implements ModuloServicio{
    private final ModuloRepositorio moduloRepositorio;

    public ModuloImpl(ModuloRepositorio moduloRepositorio, LeccionRepositorio leccionRepositorio) {
        this.moduloRepositorio = moduloRepositorio;
    }

    @Override
    public List<Modulo> getallModulo() {
        return moduloRepositorio.findAll();
    }

    @Override
    public Modulo crearModulo(Modulo modulo) {
        return moduloRepositorio.save(modulo);
    }

    @Override
    public Optional<Modulo> getModuloById(String id) {
        return moduloRepositorio.findById(id);
    }

    @Override
    public Modulo updateModulo(String id, Modulo modulo) {
        Modulo existente = moduloRepositorio.findById(id).orElseThrow();
        new RuntimeException("Modulo no encontrado con id: " + id);
        existente.setTitulo(modulo.getTitulo());
        existente.setDescripcion(modulo.getDescripcion());
        return moduloRepositorio.save(existente);
    }

    @Override
    public void deleteModulo(String id) {
        moduloRepositorio.deleteById(id);

    }


}
