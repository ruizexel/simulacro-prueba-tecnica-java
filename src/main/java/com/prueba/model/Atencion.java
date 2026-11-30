package com.prueba.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Atencion
 */

@Entity
@Table(name = "atencion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Atencion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "La fecha es obligatoria")
	private LocalDateTime fecha;

	@NotBlank(message = "El motivo es obligatorio")
	@Size(max = 500, message = "El motivo no puede superar los 500 caracteres")
	@Column(nullable = false, length = 500)
	private String motivo;

	@NotNull(message = "El paciente es obligatorio")
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "paciente_id", nullable = false, foreignKey = @ForeignKey(name = "FK_atencion_paciente"))
	private Paciente paciente;

	@NotNull(message = "El empleado es obligatorio")
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "empleado_id", nullable = false, foreignKey = @ForeignKey(name = "FK_atencion_empleado"))
	private Empleado empleado;

	@NotNull(message = "El estado es obligatorio")
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Estado estado;
}
