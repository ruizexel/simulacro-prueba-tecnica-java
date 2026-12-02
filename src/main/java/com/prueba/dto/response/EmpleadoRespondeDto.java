package com.prueba.dto.response;

import com.prueba.model.Estado;
import com.prueba.model.Rol;

import lombok.Data;

/**
 * EmpleadoRespondeDto
 */
@Data 
public class EmpleadoRespondeDto {

  private Long id;

  private PersonaResponseDto persona;

  private Rol rol;

  private Estado estado;
}
