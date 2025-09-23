package com.example.SistemaDeAprendizaje.Servicio;

import com.example.SistemaDeAprendizaje.Modelo.Usuario;
import com.example.SistemaDeAprendizaje.Repositorio.UsuarioRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicioImpl implements UsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;

    public UsuarioServicioImpl(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public List<Usuario> getAllUsuario() {
        return usuarioRepositorio.findAll();
    }

    @Override
    public Usuario crearUsuario(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }
    @Override
    public Usuario getUsuarioById(Long id) {
        return usuarioRepositorio.findById(id).orElseThrow(()
                -> new RuntimeException("Usuario no encontrado con id: " + id));

    }

    @Override
    public Usuario updateUsuario(Long id, Usuario usuario) {
        Usuario existente = usuarioRepositorio.findById(id).orElseThrow(()->
                new RuntimeException("usuario no encontrado con id"+ id));
       if (usuario.getNombre() != null){
           existente.setNombre(usuario.getNombre());
       }
       existente.setContraseña(usuario.getContraseña());
       existente.setEmail(usuario.getEmail());
        existente.setCursosDictados(usuario.getCursosDictados());
        existente.setCursosInscripto(usuario.getCursosInscripto());
        existente.setRol(usuario.getRol());
        existente.setFechaRegistro(usuario.getFechaRegistro());
        existente.setPreferenciaAprendizaje(usuario.getPreferenciaAprendizaje());
        return usuarioRepositorio.save(existente);
    }

    @Override
    public void deleteUsuario(Long id) {
        usuarioRepositorio.deleteById(id);

    }
}
