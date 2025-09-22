package com.example.SistemaDeAprendizaje.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "lecciones")
public class Leccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
   private String titulo;
   private String contenido;
   private String tipoRecurso;
   private int duracion;
   @ManyToOne
    @JoinColumn(name="modulo_id")
    private Modulo modulo;
}
