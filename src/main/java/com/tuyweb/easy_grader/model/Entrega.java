package com.tuyweb.easy_grader.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Entrega {
  @Id
  @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
  Long id;
  Date fechaEntrega;
  Float calificacion;
  String comentarios;
  String contenido;

  // Relacione con Usuario y Evidencia
  @ManyToOne
  @JoinColumn(name = "usuario_id")
  Usuario usuario;
  @ManyToOne
  @JoinColumn(name = "evidencia_id")
  Evidencia evidencia;

}
