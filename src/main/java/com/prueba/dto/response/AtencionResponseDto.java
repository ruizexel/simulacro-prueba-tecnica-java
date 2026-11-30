package com.prueba.dto.response;

import java.time.LocalDate;

import com.prueba.model.Estado;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AtencionResponseDto
 */

@Data 
public record AtencionResponseDto {

  private Long id;
  private LocalDate fecha;
  private String motivo;
  private PacienteResponseDto paciente;
  private EmpleadoRespondeDto empleado;
  private Estado estado
}
