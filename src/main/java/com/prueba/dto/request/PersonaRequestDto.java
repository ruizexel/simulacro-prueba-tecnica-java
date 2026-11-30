package com.prueba.dto.request;

import com.prueba.model.Estado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * PersonaRequestDto
 */
@Data 
public class PersonaRequestDto {

  @NotBlank (message = "El nombre no debe ser vacio o nulleable")
  private String nombre;

  @NotBlank (message = "El email no debe ser vacio o nulleable")
  private String email;

  @NotNull (message = "El estado es obligatorio")
  private Estado estado;

}
