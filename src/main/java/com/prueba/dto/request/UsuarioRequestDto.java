package com.prueba.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * UsuarioRequestDto
 */
public class UsuarioRequestDto {

  @NotBlank (message = "El usuario no puede ser vacio o nulleable")
  private String usuario;

  @NotBlank (message = "La contrasena no pude ser vacia o nulleable")
  private String contrasena;

  @NotNull (message = "La persona es obligatoria")
  private Long personaId;
}
