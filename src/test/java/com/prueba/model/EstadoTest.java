package com.prueba.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class EstadoTest {

	@Test
	void contieneExactamenteLosValoresEsperados() {
		assertArrayEquals(
				new Estado[] { Estado.ACTIVO, Estado.INACTIVO, Estado.PENDIENTE, Estado.FINALIZADO, Estado.CANCELADO },
				Estado.values(),
				"Estado debe contener exactamente ACTIVO, INACTIVO, PENDIENTE, FINALIZADO y CANCELADO");
	}
}
