package com.example.SistemaDeAprendizaje.Controlador;

import com.example.SistemaDeAprendizaje.Modelo.Usuario;
import com.example.SistemaDeAprendizaje.Servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioControlador {
    @Autowired
   private UsuarioServicio usuarioServicio;
    @GetMapping
    public List<Usuario> getallUsuario(Long id){
        return usuarioServicio.getAllUsuario();
    }
    @GetMapping("/{id}")
    public List<Usuario> listUsuarios() {
        return usuarioServicio.getAllUsuario();
    }
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioServicio.crearUsuario(usuario);
    }
    @PutMapping("/{id}")
    public Usuario updateUsuario(@PathVariable Long id,@RequestBody Usuario usuario){
        usuario.setNombre(usuario.getNombre());
        usuario.setContraseña(usuario.getContraseña());
        usuario.setEmail(usuario.getEmail());
        usuario.setCursosDictados(usuario.getCursosDictados());
        usuario.setCursosInscripto(usuario.getCursosInscripto());
        usuario.setRol(usuario.getRol());
        usuario.setFechaRegistro(usuario.getFechaRegistro());
        usuario.setPreferenciaAprendizaje(usuario.getPreferenciaAprendizaje());
        return usuarioServicio.updateUsuario(id,usuario);
    }
    @DeleteMapping("/{id}")
    public void deleteUsuario(@PathVariable Long id){
        usuarioServicio.deleteUsuario(id);
    }

}
