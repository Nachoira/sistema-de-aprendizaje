package com.example.SistemaDeAprendizaje.Modelo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @NotNull(message = "el email no puede ser nulo")
    private String email;
    private String contraseña;
    private String rol;
    private LocalDateTime fechaRegistro;
    private String preferenciaAprendizaje;

    @ManyToMany
    @JoinTable(name = "inscripciones",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "curso_id")
    )
    private List<Curso> cursosInscripto = new ArrayList<>();
    @OneToMany(mappedBy = "instructor")
    private List<Curso> cursosDictados = new ArrayList<>();

    // Constructor vacío obligatorio
    public Usuario() {
    }

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public Usuario(Long id, String contraseña, String rol, LocalDateTime fechaRegistro, String preferenciaAprendizaje) {
        this.id = id;
        this.contraseña = contraseña;
        this.rol = rol;
        this.fechaRegistro = fechaRegistro;
        this.preferenciaAprendizaje = preferenciaAprendizaje;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getPreferenciaAprendizaje() {
        return preferenciaAprendizaje;
    }

    public void setPreferenciaAprendizaje(String preferenciaAprendizaje) {
        this.preferenciaAprendizaje = preferenciaAprendizaje;
    }

    public List<Curso> getCursosInscripto() {
        return cursosInscripto;
    }

    public void setCursosInscripto(List<Curso> cursosInscripto) {
        cursosInscripto = cursosInscripto;
    }

    public List<Curso> getCursosDictados() {
        return cursosDictados;
    }

    public void setCursosDictados(List<Curso> cursosDictados) {
        this.cursosDictados = cursosDictados;
    }
}


