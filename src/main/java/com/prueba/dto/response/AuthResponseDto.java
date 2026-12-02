package com.prueba.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AuthLoginResponseDto
 */

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class AuthResponseDto {

  private String mensaje;
  private String token;
  private String tipoDeToken;


  public AuthResponseDto(String mensaje){
    this.mensaje = mensaje;
  }

  public AuthResponseDto(String token, String tipoDeToken){
    this.token = token;
    this.tipoDeToken = tipoDeToken;
    this.mensaje = "Login exitoso";
  }
}
