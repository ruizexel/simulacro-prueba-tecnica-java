package com.prueba.dto.response;

import lombok.Data;

/**
 * MedicoEspecialidadResponseDto
 */

@Data 
public class MedicoEspecialidadResponseDto {

  private Long id;

  private EmpleadoRespondeDto empleado;

  private EspecialidadResponseDto especialidad;
}
