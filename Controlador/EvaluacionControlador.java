package com.example.SistemaDeAprendizaje.Controlador;

import com.example.SistemaDeAprendizaje.Modelo.Evaluacion;
import com.example.SistemaDeAprendizaje.Servicio.EvaluacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/evaluacion")
public class EvaluacionControlador {
    @Autowired
    private EvaluacionServicio evaluacionServicio;
    @GetMapping
    public List<Evaluacion> getAll(){
        return evaluacionServicio.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Evaluacion> getById(@PathVariable Long id){
        Evaluacion evaluacion = evaluacionServicio.findById(id);
        return ResponseEntity.ok(evaluacion);
    }
    @PostMapping
    public  Evaluacion create(@RequestBody Evaluacion evaluacion){
        return evaluacionServicio.create(evaluacion);
    }
    @PutMapping("/{id}")
    public  ResponseEntity<Evaluacion>update(@PathVariable Long id, @RequestBody Evaluacion evaluacion){
        Evaluacion actualizado = evaluacionServicio.update(id,evaluacion);
        return ResponseEntity.ok(actualizado);
    }
    @DeleteMapping("/{id}")
    void delete(Long id){}
}
