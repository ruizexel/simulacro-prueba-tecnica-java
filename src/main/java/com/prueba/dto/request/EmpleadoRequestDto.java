package com.prueba.dto.request;

import com.prueba.model.Estado;
import com.prueba.model.Rol;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * EmpleadoRequestDto
 */

@Data 
public class EmpleadoRequestDto {

  @NotNull (message = "El id de persona no debe ser nulleable")
  private Long personaId;

  @NotNull (message = "El rol no debe ser vacio")
  private Rol rol;

  @NotNull (message = "El estado no debe ser vacio")
  private Estado estado;
}
