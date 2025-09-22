package com.example.SistemaDeAprendizaje.Controlador;

import com.example.SistemaDeAprendizaje.Modelo.Progreso;
import com.example.SistemaDeAprendizaje.Servicio.ProgresoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/progreso")
public class ProgresoControlador {
    @Autowired
        private ProgresoServicio progresoServicio;
    @GetMapping
    public List<Progreso> getAll(){
        return progresoServicio.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Progreso> getById(@PathVariable Long id){
        Progreso progreso = progresoServicio.findById(id);
        return ResponseEntity.ok(progreso);
    }
    @PostMapping
    public Progreso create(@RequestBody Progreso progreso){
        return progresoServicio.create(progreso);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Progreso> updateProgreso(Long id,Progreso progreso){
        Progreso actualizado = progresoServicio.update(id,progreso);
        return ResponseEntity.ok(actualizado);
    }
    @DeleteMapping("/{id}")
    void  delete(Long id){}
}
