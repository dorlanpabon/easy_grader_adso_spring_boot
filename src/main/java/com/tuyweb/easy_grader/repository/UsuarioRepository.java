package com.tuyweb.easy_grader.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tuyweb.easy_grader.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  Optional<Usuario> findByNombreAndClave(String nombre, String clave);
}
