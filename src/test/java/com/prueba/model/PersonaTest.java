package com.prueba.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class PersonaTest {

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
	void gettersYSettersPermitenLeerEscribirLosCuatroCampos() {
		Persona persona = new Persona();
		escribir(persona, "id", 1L);
		escribir(persona, "nombre", "Ana");
		escribir(persona, "email", "ana@ejemplo.com");
		escribir(persona, "estado", Estado.ACTIVO);

		assertEquals(Long.valueOf(1L), leer(persona, "id"));
		assertEquals("Ana", leer(persona, "nombre"));
		assertEquals("ana@ejemplo.com", leer(persona, "email"));
		assertEquals(Estado.ACTIVO, leer(persona, "estado"));
	}

	@Test
	void nombreEnBlancoONuloEsRechazado() {
		for (String nombre : new String[] { "", "   ", null }) {
			Persona persona = personaValida();
			escribir(persona, "nombre", nombre);
			assertCampoRechazado(persona, "nombre", "nombre = " + nombre);
		}
	}

	@Test
	void emailEnBlancoNuloOConFormatoInvalidoEsRechazado() {
		for (String email : new String[] { "", "   ", null, "correo-invalido" }) {
			Persona persona = personaValida();
			escribir(persona, "email", email);
			assertCampoRechazado(persona, "email", "email = " + email);
		}
	}

	@Test
	void estadoNuloEsRechazado() {
		Persona persona = personaValida();
		escribir(persona, "estado", null);
		assertCampoRechazado(persona, "estado", "estado = null");
	}

	@Test
	void todosLosValoresDelEnumEstadoSonAceptados() {
		for (Estado estado : Estado.values()) {
			Persona persona = personaValida();
			escribir(persona, "estado", estado);
			assertTrue(validator.validate(persona).isEmpty(),
					() -> "El estado " + estado + " debería ser válido");
		}
	}

	@Test
	void personaConDatosValidosNoTieneErroresDeValidacion() {
		assertTrue(validator.validate(personaValida()).isEmpty(),
				"Una persona con datos válidos no debería tener errores de validación");
	}

	@Test
	void personaEsEntidadMapeadaALaTablaPersona() {
		assertNotNull(Persona.class.getAnnotation(Entity.class), "Persona debe ser una entidad JPA");
		Table tabla = Persona.class.getAnnotation(Table.class);
		assertNotNull(tabla, "Persona debe tener @Table");
		assertEquals("persona", tabla.name(), "@Table debe llamarse persona");
	}

	@Test
	void idEsClavePrimariaAutogenerada() throws Exception {
		Field id = Persona.class.getDeclaredField("id");
		assertNotNull(id.getAnnotation(Id.class), "id debe tener @Id");
		GeneratedValue generado = id.getAnnotation(GeneratedValue.class);
		assertNotNull(generado, "id debe tener @GeneratedValue");
		assertEquals(GenerationType.IDENTITY, generado.strategy(),
				"id debe generarse con IDENTITY");
	}

	@Test
	void emailEsUnicoYValidado() throws Exception {
		Field email = Persona.class.getDeclaredField("email");
		assertNotNull(email.getAnnotation(NotBlank.class), "email debe tener @NotBlank");
		assertNotNull(email.getAnnotation(Email.class), "email debe tener @Email");
		assertTrue(emailEstaDeclaradoUnico(email),
				"email debe ser único, ya sea por @Table.uniqueConstraints o por @Column(unique = true)");
	}

	private static boolean emailEstaDeclaradoUnico(Field email) {
		Table tabla = Persona.class.getAnnotation(Table.class);
		boolean unicoEnTabla = tabla != null && Arrays.stream(tabla.uniqueConstraints())
				.flatMap(restriccion -> Arrays.stream(restriccion.columnNames()))
				.anyMatch("email"::equals);
		Column columna = email.getAnnotation(Column.class);
		boolean unicoEnColumna = columna != null && columna.unique();
		return unicoEnTabla || unicoEnColumna;
	}

	@Test
	void estadoEsUnEnumGuardadoComoTextoYObligatorio() throws Exception {
		Field estado = Persona.class.getDeclaredField("estado");
		assertEquals(Estado.class, estado.getType(), "El campo estado debe ser de tipo Estado");
		assertNotNull(estado.getAnnotation(NotNull.class), "estado debe tener @NotNull");
		assertNull(estado.getAnnotation(NotBlank.class), "estado ya no debe tener @NotBlank");
		Enumerated enumerado = estado.getAnnotation(Enumerated.class);
		assertNotNull(enumerado, "estado debe tener @Enumerated");
		assertEquals(EnumType.STRING, enumerado.value(),
				"estado debe guardarse por nombre (EnumType.STRING), no por número");
	}

	@Test
	void losCuatroCamposSiguenSiendoPrivados() throws Exception {
		for (String campo : List.of("id", "nombre", "email", "estado")) {
			Field field = Persona.class.getDeclaredField(campo);
			assertTrue(Modifier.isPrivate(field.getModifiers()),
					() -> "El campo " + campo + " debe seguir siendo privado");
		}
	}

	private static Persona personaValida() {
		Persona persona = new Persona();
		escribir(persona, "id", 1L);
		escribir(persona, "nombre", "Ana");
		escribir(persona, "email", "ana@ejemplo.com");
		escribir(persona, "estado", Estado.ACTIVO);
		return persona;
	}

	private static void assertCampoRechazado(Persona persona, String campo, String descripcion) {
		Set<String> camposConError = validator.validate(persona).stream()
				.map(violacion -> violacion.getPropertyPath().toString())
				.collect(Collectors.toSet());
		assertTrue(camposConError.contains(campo),
				() -> "Se esperaba rechazar " + descripcion + ", pero los campos con error fueron " + camposConError);
	}

	private static void escribir(Persona persona, String campo, Object valor) {
		Method setter = Arrays.stream(Persona.class.getMethods())
				.filter(metodo -> metodo.getName().equals(nombreMetodo("set", campo))
						&& metodo.getParameterCount() == 1)
				.findFirst()
				.orElseThrow(() -> new AssertionError("Falta el setter " + nombreMetodo("set", campo) + " en Persona"));
		try {
			setter.invoke(persona, valor);
		} catch (ReflectiveOperationException ex) {
			throw new AssertionError("No se pudo invocar el setter de " + campo, ex);
		}
	}

	private static Object leer(Persona persona, String campo) {
		Method getter = Arrays.stream(Persona.class.getMethods())
				.filter(metodo -> metodo.getName().equals(nombreMetodo("get", campo))
						&& metodo.getParameterCount() == 0)
				.findFirst()
				.orElseThrow(() -> new AssertionError("Falta el getter " + nombreMetodo("get", campo) + " en Persona"));
		try {
			return getter.invoke(persona);
		} catch (ReflectiveOperationException ex) {
			throw new AssertionError("No se pudo invocar el getter de " + campo, ex);
		}
	}

	private static String nombreMetodo(String prefijo, String campo) {
		return prefijo + Character.toUpperCase(campo.charAt(0)) + campo.substring(1);
	}
}
