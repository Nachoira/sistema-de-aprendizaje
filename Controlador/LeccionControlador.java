package com.example.SistemaDeAprendizaje.Controlador;

import com.example.SistemaDeAprendizaje.Modelo.Leccion;
import com.example.SistemaDeAprendizaje.Modelo.Modulo;
import com.example.SistemaDeAprendizaje.Servicio.LeccionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lecciones")
public class LeccionControlador {
    @Autowired
    private LeccionServicio leccionServicio;
    @GetMapping()
    public List<Leccion> getallLeccion() {
        return leccionServicio.getallLeccion();
    }

    @PostMapping
    public Leccion crearLeccion(@RequestBody Leccion leccion) {
        return leccionServicio.crearLeccion(leccion);
    }

    @GetMapping("/id")
    public List<Leccion> getLeccionByid(@PathVariable String id) {
        return leccionServicio.getallLeccion();
    }

    @PutMapping("/{id}")
    public Leccion updateModulo(@PathVariable String id, @RequestBody Leccion leccion) {
        return leccionServicio.updateLeccion(leccion, id);
    }

    @DeleteMapping("/{id}")
    public void deleteModulo(@PathVariable String id) {
        leccionServicio.deleteLeccion(id);
    }
}
