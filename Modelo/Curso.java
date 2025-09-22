package com.example.SistemaDeAprendizaje.Modelo;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String titulo;
    private String descripcion;
    private String nivel;
    private String categoria;
    private LocalDateTime fechaCreacion;
    @ManyToOne
    @JoinColumn(name = "instructor_id")//crea la columna en la tabla curso
    private Usuario instructor;

    @ManyToMany(mappedBy = "cursosInscripto")
    private List<Usuario> estudiantes = new ArrayList<>();
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Modulo> modulos = new ArrayList<>();

    public Curso(){}

    public Curso(int id, String titulo, String descripcion, Usuario instructor) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.instructor = instructor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Usuario getInstructor() {
        return instructor;
    }

    public void setInstructor(Usuario instructor) {
        this.instructor = instructor;
    }
}

