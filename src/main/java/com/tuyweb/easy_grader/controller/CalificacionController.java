package com.tuyweb.easy_grader.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuyweb.easy_grader.model.Entrega;
import com.tuyweb.easy_grader.repository.EntregaRepository;

@RestController
@RequestMapping("/calificaciones")
public class CalificacionController {

  private final EntregaRepository entregaRepository;

  public CalificacionController(EntregaRepository entregaRepository) {
    this.entregaRepository = entregaRepository;
  }

  @GetMapping
  public List<Entrega> getCalificaciones() {
    return entregaRepository.findAll();
  }
}
