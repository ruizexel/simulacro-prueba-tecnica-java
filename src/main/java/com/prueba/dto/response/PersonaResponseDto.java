package com.prueba.dto.response;

import com.prueba.model.Estado;

import lombok.Data;

/**
 * PersonaResponseDto
 */
@Data 
public class PersonaResponseDto {

  private Long id;
  private String nombre;
  private String email;
  private Estado estado;
}
