package com.prueba.dto.response;

import com.prueba.model.Estado;

import lombok.Data;

/**
 * EspecialistaResponseDto
 */

@Data 
public class EspecialidadResponseDto {

  private Long id;
  private String nombre;
  private Estado estado;
}
