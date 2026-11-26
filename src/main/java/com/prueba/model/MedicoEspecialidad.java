package com.prueba.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * medicoEspecialidad
 */

@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Table (name = "medicoc_especialidad")
public class MedicoEspecialidad {
  
  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long id;


  @ManyToOne 
  @JoinColumn (name = "empleado_id", nullable = false, foreignKey = @ForeignKey (name = "FK_medico_especialidad_empleado"))
  private Empleado empleado;

  @ManyToMany 
  @JoinColumn (name = "especialidad_id", nullable = false, foreignKey = @ForeignKey (name = "FK_medico_especialidad_especialidad"))
  private Especialidad especialidad;
}
