package com.prueba.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Especialidad
 */
@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Table (name = "especialidad", uniqueConstraints = @UniqueConstraint (columnNames = "nombre"))
public class Especialidad {

  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank (message = "El nombre no puede ser nulleable o vacio")
  private String nombre;

  @Enumerated (EnumType.STRING)
  @NotNull (message = "El estado no puede ser nulleable")
  private Estado estado;

  @OneToMany (mappedBy = "especialidad", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<MedicoEspecialidad> empleados = new HashSet<>();
}
