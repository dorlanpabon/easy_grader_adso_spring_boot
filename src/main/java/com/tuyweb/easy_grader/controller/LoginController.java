package com.tuyweb.easy_grader.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tuyweb.easy_grader.repository.UsuarioRepository;

@Controller
public class LoginController {

  private final UsuarioRepository usuarioRepository;

  public LoginController(UsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
  }

  @GetMapping("/login")
  public String loginView() {
    return "forward:/index.html";
  }

  @PostMapping("/login")
  public String login(@RequestParam("username") String username, @RequestParam("password") String password) {
    return usuarioRepository.findByNombreAndClave(username, password)
        .map(usuario -> "redirect:/dashboard.html")
        .orElse("redirect:/login?error=1");
  }
}
