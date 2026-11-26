package com.prueba.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class RolTest {

	@Test
	void contieneExactamenteLosValoresEsperados() {
		assertArrayEquals(
				new Rol[] { Rol.PACIENTE, Rol.MEDICO, Rol.ADMIN },
				Rol.values(),
				"Rol debe contener exactamente PACIENTE, MEDICO y ADMIN");
	}
}
