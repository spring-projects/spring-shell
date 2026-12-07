/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author David Pilar
 */
class CommandArgumentTests {

	@Test
	void testBuilderDefaultsToNonVariadic() {
		CommandArgument argument = CommandArgument.with()
			.index(1)
			.description("a description")
			.defaultValue("a default")
			.value("a value")
			.type(String.class)
			.build();

		assertEquals(1, argument.index());
		assertEquals("a description", argument.description());
		assertEquals("a default", argument.defaultValue());
		assertEquals("a value", argument.value());
		assertEquals(String.class, argument.type());
		assertFalse(argument.variadic());
	}

	@Test
	void testBuilderWithVariadic() {
		CommandArgument argument = CommandArgument.with().index(0).type(Integer.class).variadic(true).build();

		assertTrue(argument.variadic());
	}

}
