/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import java.io.PrintWriter;
import java.io.StringWriter;

import org.junit.jupiter.api.Test;

import org.springframework.shell.core.InputReader;
import org.springframework.shell.core.command.availability.Availability;
import org.springframework.shell.core.command.availability.AvailabilityProvider;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

/**
 * Tests for command availability.
 *
 * @author Mahmoud Ben Hassine
 */
public class CommandAvailabilityTests {

	@Test
	public void testCommandAvailability() throws Exception {
		// given
		Command command = new AbstractCommand("test", "A test command") {

			@Override
			public AvailabilityProvider getAvailabilityProvider() {
				return AvailabilityProvider.of(new Availability("you are not allowed to run this command"));
			}

			@Override
			public ExitStatus doExecute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		};
		StringWriter stringWriter = new StringWriter();
		CommandContext commandContext = new CommandContext(mock(ParsedInput.class), mock(CommandRegistry.class),
				new PrintWriter(stringWriter), mock(InputReader.class));

		// when
		ExitStatus exitStatus = command.execute(commandContext);

		// then
		assertEquals(ExitStatus.AVAILABILITY_ERROR, exitStatus);
		assertEquals(
				"Command 'test' exists but is not currently available because you are not allowed to run this command",
				stringWriter.toString().trim());
	}

}
