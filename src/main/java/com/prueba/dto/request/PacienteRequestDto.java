package com.prueba.dto.request;

import com.prueba.model.Estado;
import com.prueba.model.Rol;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * PacienteRequestDto
 */

@Data 
public class PacienteRequestDto {

  @NotNull (message = "El id de persona es obligatorio")
  private Long personaId;

  @NotNull (message = "El rol es obligatorio")
  private Rol rol;

  @NotNull (message = "El estado es obligatorio")
  private Estado estado;
}
