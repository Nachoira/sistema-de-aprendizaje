package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioServicio {
    List<Usuario> getAllUsuario();
    Usuario getUsuarioById(Long id);
    Usuario crearUsuario(Usuario usuario);
    Usuario updateUsuario(Long id, Usuario usuario);
    void deleteUsuario(Long id);
}

