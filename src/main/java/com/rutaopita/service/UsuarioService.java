package com.rutaopita.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rutaopita.model.Usuario;
import com.rutaopita.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorNombre(String nombre) {
        return usuarioRepository.findById(nombre).orElse(null);
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizar(String nombreAnterior, Usuario usuario) {

        if (nombreAnterior != null
                && !nombreAnterior.isBlank()
                && !nombreAnterior.equals(usuario.getNombre())) {

            usuarioRepository.deleteById(nombreAnterior);
        }

        return usuarioRepository.save(usuario);
    }

    public void eliminar(String nombre) {
        usuarioRepository.deleteById(nombre);
    }
}