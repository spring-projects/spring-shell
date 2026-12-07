/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import java.io.Console;

import org.jspecify.annotations.Nullable;

/**
 * Input provider based on the JVM's system {@link Console}.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class ConsoleInputProvider implements InputProvider {

	private final Console console;

	private String prompt = "$>";

	/**
	 * Create a new {@link ConsoleInputProvider} instance.
	 */
	public ConsoleInputProvider() {
		this.console = System.console();
	}

	/**
	 * Create a new {@link ConsoleInputProvider} instance.
	 * @param console the system console
	 */
	public ConsoleInputProvider(Console console) {
		this.console = console;
	}

	@Override
	public @Nullable String readInput() throws Exception {
		return this.console.readLine(this.prompt);
	}

	public Console getConsole() {
		return this.console;
	}

}
