package com.prueba.dto.request;

import com.prueba.model.Estado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * EspecialidadRequestDto
 */

@Data 
public class EspecialidadRequestDto {

  @NotBlank (message = "El nombre no puede ser vacio o nulleable")
  private String nombre;

  @NotNull (message = "El estado debe ser obligatorio")
  private Estado estado;
}
