package com.tuyweb.easy_grader.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuyweb.easy_grader.model.Usuario;
import com.tuyweb.easy_grader.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

  private final UsuarioRepository usuarioRepository;

  public UsuarioController(UsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
  }

  @GetMapping
  public List<Usuario> getUsuarios() {
    return usuarioRepository.findAll();
  }

  @GetMapping("crear")
  public String crearUsuario(@RequestParam("name") String name) {
    Usuario usuario = new Usuario();
    usuario.setNombre(name);
    usuario.setCorreo(name + "@example.com");
    usuario.setClave("password");
    usuario.setRol("estudiante");
    usuarioRepository.save(usuario);
    return "Usuario creado: " + name;
  }

}
