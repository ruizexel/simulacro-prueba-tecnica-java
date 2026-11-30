package com.prueba.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Empleado
 */

@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Table (name = "empleado")
@Builder 
public class Empleado {

  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne 
  @JoinColumn (name = "persona_id", nullable = false, foreignKey = @ForeignKey (name = "FK_empleado_persona"))
  private Persona persona;

  @Enumerated (EnumType.STRING)
  @NotNull (message = "El rol no puede ser nullable")
  private Rol rol;

  @Enumerated (EnumType.STRING)
  @NotNull (message = "El estado no puede ser nullable")
  private Estado estado;


  @OneToMany (mappedBy = "empleado", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<MedicoEspecialidad> especialidades = new HashSet<>();
}
