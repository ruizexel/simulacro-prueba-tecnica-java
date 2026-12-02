package com.prueba.dto.response;

import lombok.Data;

/**
 * UsuarioResponseDto
 */

@Data 
public class UsuarioResponseDto {

  private Long id;

  private UsuarioResponseDto usuario;
  private PersonaResponseDto persona;
}
