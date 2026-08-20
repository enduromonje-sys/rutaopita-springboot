package com.rutaopita.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rutaopita.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {

}