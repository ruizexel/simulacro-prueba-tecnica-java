package com.prueba.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Usuario
 */

@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
@Table (name = "usuario", uniqueConstraints = @UniqueConstraint (columnNames = "usuario"))
public class Usuario {

  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank (message = "El usuario es obligatorio")
  private String usuario;

  @NotBlank (message = "La contraseña es obligatorio")
  private String contrasena;

  @OneToOne 
  @JoinColumn (name = "persona_id", nullable = false, foreignKey = @ForeignKey (name = "FK_usuario_persona"))
  private Persona persona;
}
