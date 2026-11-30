package com.prueba.dto.request;

import java.time.LocalDate;

import com.prueba.model.Estado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * AtencionRequestDto
 */

@Data 
public class AtencionRequestDto {

  @NotNull (message = "La fecha no puede ser nulleable")
  private LocalDate fecha;

  @NotBlank (message = "El motivo no puede ser vacion o nulleable")
  private String motivo;

  @NotNull (message = "El id de paciente no debe ser nulleable")
  private Long pacienteId;

  @NotNull (message = "El id de empleado no debe ser nulleable")
  private Long empleadoId;

  @NotNull (message = "El estado no debe ser nulleable")
  private Estado estado;
}
