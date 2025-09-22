package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Curso;
import com.example.SistemaDeAprendizaje.Repositorio.CursoRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CursoServicioImpl implements CursoServicio {

    private final CursoRepositorio cursoRepositorio;

    // Constructor: Spring inyecta el repositorio automáticamente
    public CursoServicioImpl(CursoRepositorio cursoRepositorio) {
        this.cursoRepositorio = cursoRepositorio;
    }

    @Override
    public List<Curso> getallCurso() {
        return cursoRepositorio.findAll();
    }

    @Override
    public Curso crearCurso(Curso curso) {
        return cursoRepositorio.save(curso);
    }

    @Override
    public Optional<Curso> getCursoById(String id) {
        return cursoRepositorio.findById(id);
    }

    @Override
    public Curso updateCurso(Curso curso, String id) {
        Curso existente = cursoRepositorio.findById(id).orElseThrow(() ->
                new RuntimeException("Curso no encontrado con id " + id));;
         existente.setTitulo(curso.getTitulo());
         existente.setDescripcion(curso.getDescripcion());
        return cursoRepositorio.save(existente);
    }


    @Override
    public void deleteCurso(Curso curso, String id) {
        cursoRepositorio.deleteById(id);

    }
}
