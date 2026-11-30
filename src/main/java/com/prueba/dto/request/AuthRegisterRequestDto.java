package com.prueba.dto.request;

import com.prueba.model.Rol;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * AuthRegisterRequestDto
 */
public class AuthRegisterRequestDto {

  @NotBlank (message = "El usuario es obligatorio")
  private String usuario;

  @NotBlank (message = "La contraseña es obligatorio")
  private String contrasena;

  @NotNull (message = "El rol es obligatorio")
  private Rol rol;

  @NotNull (message = "La persona es obligatorio")
  private Long personaId;

}
