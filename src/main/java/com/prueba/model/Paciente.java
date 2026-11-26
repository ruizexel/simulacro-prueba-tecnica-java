package com.prueba.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Paciente
 */

@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Table (name = "paciente")
@Builder 
public class Paciente {

  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne 
  @JoinColumn (name = "persona_id", nullable = false, foreignKey = @ForeignKey (name = "FK_paciente_persona"))
  private Persona persona;

  @NotNull (message = "El rol no debe ser nullable")
  @Enumerated (EnumType.STRING)
  private Rol rol;

  @Enumerated (EnumType.STRING)
  @NotNull (message = "El estado no debe ser nullable")
  private Estado estado;
}
