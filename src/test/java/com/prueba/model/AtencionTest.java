package com.prueba.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class AtencionTest {

	private static ValidatorFactory factory;
	private static Validator validator;

	@BeforeAll
	static void inicializarValidador() {
		factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	@AfterAll
	static void cerrarValidador() {
		factory.close();
	}

	@Test
	void atencionEsEntidadMapeadaALaTablaAtencion() {
		assertNotNull(Atencion.class.getAnnotation(Entity.class), "Atencion debe ser una entidad JPA");
		Table tabla = Atencion.class.getAnnotation(Table.class);
		assertNotNull(tabla, "Atencion debe tener @Table");
		assertEquals("atencion", tabla.name(), "@Table debe llamarse atencion");
	}

	@Test
	void idEsLongPrivadoClavePrimariaAutogenerada() throws Exception {
		Field id = Atencion.class.getDeclaredField("id");
		assertEquals(Long.class, id.getType(), "id debe ser de tipo Long");
		assertTrue(Modifier.isPrivate(id.getModifiers()), "id debe ser privado");
		assertNotNull(id.getAnnotation(Id.class), "id debe tener @Id");
		GeneratedValue generado = id.getAnnotation(GeneratedValue.class);
		assertNotNull(generado, "id debe tener @GeneratedValue");
		assertEquals(GenerationType.IDENTITY, generado.strategy(), "id debe generarse con IDENTITY");
	}

	@Test
	void fechaEsLocalDateTimeObligatoriaYNoNulaEnBaseDeDatos() throws Exception {
		Field fecha = Atencion.class.getDeclaredField("fecha");
		assertEquals(LocalDateTime.class, fecha.getType(), "fecha debe ser de tipo LocalDateTime");
		assertTrue(Modifier.isPrivate(fecha.getModifiers()), "fecha debe ser privada");
		assertNotNull(fecha.getAnnotation(NotNull.class), "fecha debe tener @NotNull");
		Column columna = fecha.getAnnotation(Column.class);
		assertNotNull(columna, "fecha debe tener @Column");
		assertFalse(columna.nullable(), "La columna fecha no debe admitir nulos");
	}

	@Test
	void motivoEsTextoObligatorioConLongitudMaximaDe500() throws Exception {
		Field motivo = Atencion.class.getDeclaredField("motivo");
		assertEquals(String.class, motivo.getType(), "motivo debe ser de tipo String");
		assertTrue(Modifier.isPrivate(motivo.getModifiers()), "motivo debe ser privado");
		assertNotNull(motivo.getAnnotation(NotBlank.class), "motivo debe tener @NotBlank");
		Size tamano = motivo.getAnnotation(Size.class);
		assertNotNull(tamano, "motivo debe tener @Size");
		assertEquals(500, tamano.max(), "motivo debe limitarse a 500 caracteres");
		Column columna = motivo.getAnnotation(Column.class);
		assertNotNull(columna, "motivo debe tener @Column");
		assertFalse(columna.nullable(), "La columna motivo no debe admitir nulos");
		assertEquals(500, columna.length(), "La columna motivo debe tener longitud 500");
	}

	@Test
	void pacienteEsMuchosAUnoObligatorio() throws Exception {
		Field paciente = Atencion.class.getDeclaredField("paciente");
		assertEquals(Paciente.class, paciente.getType(), "paciente debe ser de tipo Paciente");
		assertTrue(Modifier.isPrivate(paciente.getModifiers()), "paciente debe ser privado");
		ManyToOne relacion = paciente.getAnnotation(ManyToOne.class);
		assertNotNull(relacion, "paciente debe tener @ManyToOne");
		assertFalse(relacion.optional(), "La relacion con paciente debe ser obligatoria");
		JoinColumn columna = paciente.getAnnotation(JoinColumn.class);
		assertNotNull(columna, "paciente debe tener @JoinColumn");
		assertEquals("paciente_id", columna.name(), "La columna de union debe llamarse paciente_id");
		assertFalse(columna.nullable(), "La columna paciente_id no debe admitir nulos");
		assertEquals("FK_atencion_paciente", columna.foreignKey().name(),
				"La llave foranea debe llamarse FK_atencion_paciente");
		assertNotNull(paciente.getAnnotation(NotNull.class), "paciente debe tener @NotNull");
	}

	@Test
	void empleadoEsMuchosAUnoObligatorio() throws Exception {
		Field empleado = Atencion.class.getDeclaredField("empleado");
		assertEquals(Empleado.class, empleado.getType(), "empleado debe ser de tipo Empleado");
		assertTrue(Modifier.isPrivate(empleado.getModifiers()), "empleado debe ser privado");
		ManyToOne relacion = empleado.getAnnotation(ManyToOne.class);
		assertNotNull(relacion, "empleado debe tener @ManyToOne");
		assertFalse(relacion.optional(), "La relacion con empleado debe ser obligatoria");
		JoinColumn columna = empleado.getAnnotation(JoinColumn.class);
		assertNotNull(columna, "empleado debe tener @JoinColumn");
		assertEquals("empleado_id", columna.name(), "La columna de union debe llamarse empleado_id");
		assertFalse(columna.nullable(), "La columna empleado_id no debe admitir nulos");
		assertEquals("FK_atencion_empleado", columna.foreignKey().name(),
				"La llave foranea debe llamarse FK_atencion_empleado");
		assertNotNull(empleado.getAnnotation(NotNull.class), "empleado debe tener @NotNull");
	}

	@Test
	void estadoEsEnumGuardadoComoTextoYObligatorio() throws Exception {
		Field estado = Atencion.class.getDeclaredField("estado");
		assertEquals(Estado.class, estado.getType(), "estado debe ser de tipo Estado");
		assertTrue(Modifier.isPrivate(estado.getModifiers()), "estado debe ser privado");
		Enumerated enumerado = estado.getAnnotation(Enumerated.class);
		assertNotNull(enumerado, "estado debe tener @Enumerated");
		assertEquals(EnumType.STRING, enumerado.value(), "estado debe guardarse por nombre (EnumType.STRING)");
		assertNotNull(estado.getAnnotation(NotNull.class), "estado debe tener @NotNull");
		Column columna = estado.getAnnotation(Column.class);
		assertNotNull(columna, "estado debe tener @Column");
		assertFalse(columna.nullable(), "La columna estado no debe admitir nulos");
		assertEquals(20, columna.length(), "La columna estado debe tener longitud 20");
	}

	@Test
	void laTablaDeclaraIndicesSobrePacienteEmpleadoYFecha() {
		Table tabla = Atencion.class.getAnnotation(Table.class);
		assertNotNull(tabla, "Atencion debe tener @Table");
		Set<String> columnasIndexadas = Arrays.stream(tabla.indexes())
				.map(Index::columnList)
				.collect(Collectors.toSet());
		assertTrue(columnasIndexadas.contains("paciente_id"), "Debe existir un indice sobre paciente_id");
		assertTrue(columnasIndexadas.contains("empleado_id"), "Debe existir un indice sobre empleado_id");
		assertTrue(columnasIndexadas.contains("fecha"), "Debe existir un indice sobre fecha");
	}

	@Test
	void gettersYSettersPermitenLeerEscribirLosSeisCampos() {
		Atencion atencion = new Atencion();
		LocalDateTime fecha = LocalDateTime.of(2026, 11, 28, 10, 30);
		Paciente paciente = new Paciente();
		Empleado empleado = new Empleado();

		escribir(atencion, "id", 1L);
		escribir(atencion, "fecha", fecha);
		escribir(atencion, "motivo", "Dolor de cabeza");
		escribir(atencion, "paciente", paciente);
		escribir(atencion, "empleado", empleado);
		escribir(atencion, "estado", Estado.PENDIENTE);

		assertEquals(Long.valueOf(1L), leer(atencion, "id"));
		assertEquals(fecha, leer(atencion, "fecha"));
		assertEquals("Dolor de cabeza", leer(atencion, "motivo"));
		assertEquals(paciente, leer(atencion, "paciente"));
		assertEquals(empleado, leer(atencion, "empleado"));
		assertEquals(Estado.PENDIENTE, leer(atencion, "estado"));
	}

	@Test
	void fechaNulaEsRechazada() {
		Atencion atencion = atencionValida();
		escribir(atencion, "fecha", null);
		assertCampoRechazado(atencion, "fecha", "fecha = null");
	}

	@Test
	void motivoNuloBlancoOConMasDe500CaracteresEsRechazado() {
		for (String motivo : new String[] { null, "", "   ", "a".repeat(501) }) {
			Atencion atencion = atencionValida();
			escribir(atencion, "motivo", motivo);
			assertCampoRechazado(atencion, "motivo", "motivo = " + describir(motivo));
		}
	}

	@Test
	void motivoDe500CaracteresEsAceptado() {
		Atencion atencion = atencionValida();
		escribir(atencion, "motivo", "a".repeat(500));
		assertTrue(validator.validate(atencion).isEmpty(),
				"Un motivo de 500 caracteres deberia ser valido");
	}

	@Test
	void pacienteNuloEsRechazado() {
		Atencion atencion = atencionValida();
		escribir(atencion, "paciente", null);
		assertCampoRechazado(atencion, "paciente", "paciente = null");
	}

	@Test
	void empleadoNuloEsRechazado() {
		Atencion atencion = atencionValida();
		escribir(atencion, "empleado", null);
		assertCampoRechazado(atencion, "empleado", "empleado = null");
	}

	@Test
	void estadoNuloEsRechazado() {
		Atencion atencion = atencionValida();
		escribir(atencion, "estado", null);
		assertCampoRechazado(atencion, "estado", "estado = null");
	}

	@Test
	void todosLosValoresDelEnumEstadoSonAceptados() {
		for (Estado estado : Estado.values()) {
			Atencion atencion = atencionValida();
			escribir(atencion, "estado", estado);
			assertTrue(validator.validate(atencion).isEmpty(),
					() -> "El estado " + estado + " deberia ser valido");
		}
	}

	@Test
	void atencionConDatosValidosNoTieneErroresDeValidacion() {
		assertTrue(validator.validate(atencionValida()).isEmpty(),
				"Una atencion con datos validos no deberia tener errores de validacion");
	}

	@Test
	void losSeisCamposSiguenSiendoPrivados() throws Exception {
		for (String campo : List.of("id", "fecha", "motivo", "paciente", "empleado", "estado")) {
			Field field = Atencion.class.getDeclaredField(campo);
			assertTrue(Modifier.isPrivate(field.getModifiers()),
					() -> "El campo " + campo + " debe seguir siendo privado");
		}
	}

	private static Atencion atencionValida() {
		Atencion atencion = new Atencion();
		escribir(atencion, "id", 1L);
		escribir(atencion, "fecha", LocalDateTime.of(2026, 11, 28, 10, 30));
		escribir(atencion, "motivo", "Control general");
		escribir(atencion, "paciente", new Paciente());
		escribir(atencion, "empleado", new Empleado());
		escribir(atencion, "estado", Estado.PENDIENTE);
		return atencion;
	}

	private static void assertCampoRechazado(Atencion atencion, String campo, String descripcion) {
		Set<String> camposConError = validator.validate(atencion).stream()
				.map(violacion -> violacion.getPropertyPath().toString())
				.collect(Collectors.toSet());
		assertTrue(camposConError.contains(campo),
				() -> "Se esperaba rechazar " + descripcion + ", pero los campos con error fueron " + camposConError);
	}

	private static String describir(String motivo) {
		if (motivo == null) {
			return "null";
		}
		return "de " + motivo.length() + " caracteres";
	}

	private static void escribir(Atencion atencion, String campo, Object valor) {
		Method setter = Arrays.stream(Atencion.class.getMethods())
				.filter(metodo -> metodo.getName().equals(nombreMetodo("set", campo))
						&& metodo.getParameterCount() == 1)
				.findFirst()
				.orElseThrow(() -> new AssertionError("Falta el setter " + nombreMetodo("set", campo) + " en Atencion"));
		try {
			setter.invoke(atencion, valor);
		} catch (ReflectiveOperationException ex) {
			throw new AssertionError("No se pudo invocar el setter de " + campo, ex);
		}
	}

	private static Object leer(Atencion atencion, String campo) {
		Method getter = Arrays.stream(Atencion.class.getMethods())
				.filter(metodo -> metodo.getName().equals(nombreMetodo("get", campo))
						&& metodo.getParameterCount() == 0)
				.findFirst()
				.orElseThrow(() -> new AssertionError("Falta el getter " + nombreMetodo("get", campo) + " en Atencion"));
		try {
			return getter.invoke(atencion);
		} catch (ReflectiveOperationException ex) {
			throw new AssertionError("No se pudo invocar el getter de " + campo, ex);
		}
	}

	private static String nombreMetodo(String prefijo, String campo) {
		return prefijo + Character.toUpperCase(campo.charAt(0)) + campo.substring(1);
	}
}
