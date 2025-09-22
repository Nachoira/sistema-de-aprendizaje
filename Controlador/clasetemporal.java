package com.example.SistemaDeAprendizaje.Controlador;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/clase")
    public class clasetemporal {
        @GetMapping
        public String clase() {
            return "clase funcionando";
        }
    }
