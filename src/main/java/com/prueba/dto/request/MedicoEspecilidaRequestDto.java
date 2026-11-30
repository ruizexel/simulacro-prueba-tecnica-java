package com.prueba.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * MedicoEspecilidaRequestDto
 */

@Data 
public class MedicoEspecilidaRequestDto {

  @NotNull (message = "El id del empleado es obligatorio")
  private Long empleadoId;

  @NotNull (message = "El id de especialidad es obligatorio")
  private Long especialidadId;
}
