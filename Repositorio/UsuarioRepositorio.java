package com.example.SistemaDeAprendizaje.Repositorio;
import com.example.SistemaDeAprendizaje.Modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario,Long> {
}
