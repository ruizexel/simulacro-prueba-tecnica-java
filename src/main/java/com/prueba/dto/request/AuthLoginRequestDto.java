package com.prueba.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * AuthLoginRequestDto
 */

@Data 
public class AuthLoginRequestDto {

  @NotBlank (message = "El usuario no debe ser vacio o nulleable")
  private String usuario;

  @NotBlank (message = "La contrasena no debe ser vacio o nulleable")
  private String contrasena;
}
