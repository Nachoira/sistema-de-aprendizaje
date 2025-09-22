package com.example.SistemaDeAprendizaje.Controlador;

import com.example.SistemaDeAprendizaje.Modelo.Curso;
import com.example.SistemaDeAprendizaje.Servicio.CursoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")

public class CursoControlador {
    @Autowired
    private CursoServicio cursoServicio;

@GetMapping
public List<Curso> getallCurso() {
    return cursoServicio.getallCurso();
}
@PostMapping
    public Curso crearCurso(@RequestBody Curso curso) {
    return cursoServicio.crearCurso(curso);
}

}