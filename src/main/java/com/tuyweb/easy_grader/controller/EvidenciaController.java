package com.tuyweb.easy_grader.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuyweb.easy_grader.model.Evidencia;
import com.tuyweb.easy_grader.repository.EvidenciaRepository;

@RestController
@RequestMapping("/evidencias")
public class EvidenciaController {

  private final EvidenciaRepository evidenciaRepository;

  public EvidenciaController(EvidenciaRepository evidenciaRepository) {
    this.evidenciaRepository = evidenciaRepository;
  }

  @GetMapping
  public List<Evidencia> getEvidencias() {
    return evidenciaRepository.findAll();
  }
}
