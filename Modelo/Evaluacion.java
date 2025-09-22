package com.example.SistemaDeAprendizaje.Modelo;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Evaluacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    @ManyToOne
    @JoinColumn(name = "leccion_id")
    private Leccion leccion;
    private double nota;
    private LocalDateTime fechaEvaluacion;
    private String observacion;

    public Evaluacion(int id, Usuario usuario, Leccion leccion, double nota, LocalDateTime fechaEvaluacion, String observacion) {
        this.id = id;
        this.usuario = usuario;
        this.leccion = leccion;
        this.nota = nota;
        this.fechaEvaluacion = fechaEvaluacion;
        this.observacion = observacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Leccion getLeccion() {
        return leccion;
    }

    public void setLeccion(Leccion leccion) {
        this.leccion = leccion;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public LocalDateTime getFechaEvaluacion() {
        return fechaEvaluacion;
    }

    public void setFechaEvaluacion(LocalDateTime fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
