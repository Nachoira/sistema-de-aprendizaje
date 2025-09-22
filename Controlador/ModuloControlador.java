package com.example.SistemaDeAprendizaje.Controlador;

import com.example.SistemaDeAprendizaje.Modelo.Modulo;
import com.example.SistemaDeAprendizaje.Servicio.CursoServicio;
import com.example.SistemaDeAprendizaje.Servicio.ModuloServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modulos")
public class ModuloControlador {
    @Autowired
    private final ModuloServicio moduloServicio;

    public ModuloControlador(ModuloServicio moduloServicio) {
        this.moduloServicio = moduloServicio;
    }

    @GetMapping()
    public List<Modulo> getAllModulos() {
        return moduloServicio.getallModulo();
    }

    @PostMapping
    public Modulo crearModulo(@RequestBody Modulo modulo) {
        return moduloServicio.crearModulo(modulo);
    }

    @GetMapping("/id")
    public List <Modulo> getModuloByid(@PathVariable String id) {
        return moduloServicio.getallModulo()
                ;
    }

    @PutMapping("/{id}")
    public Modulo updateModulo(@PathVariable String id, @RequestBody Modulo modulo) {
        return moduloServicio.updateModulo(id, modulo);
    }

    @DeleteMapping("/{id}")
    public void deleteModulo(@PathVariable String id) {
        moduloServicio.deleteModulo(id);
    }
}

