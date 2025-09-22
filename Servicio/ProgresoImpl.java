package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Progreso;
import com.example.SistemaDeAprendizaje.Repositorio.ProgresoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgresoImpl implements ProgresoServicio {
    private final ProgresoRepositorio progresoRepositorio;

    public ProgresoImpl(ProgresoRepositorio progresoRepositorio) {
        this.progresoRepositorio = progresoRepositorio;
    }

    @Override
    public List<Progreso> findAll() {
        return progresoRepositorio.findAll();
    }

    @Override
    public Progreso findById(Long id) {
        return progresoRepositorio.findById(id).orElseThrow(null);
    }

    @Override
    public Progreso create(Progreso progreso) {
        return progresoRepositorio.save(progreso);
    }

    @Override
    public Progreso update(Long id, Progreso progreso) {
        progreso.setUsuario(progreso.getUsuario());
        progreso.setCurso(progreso.getCurso());
        progreso.setPorcentaje(progreso.getPorcentaje());
        progreso.setEstado(progreso.getEstado());
        return progresoRepositorio.save(progreso);
    }

    @Override
    public void delete(Long id) {
        progresoRepositorio.deleteById(id);
    }
}
