/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import java.io.Console;

/**
 * Implementation of {@link InputReader} that reads input from the system console.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class ConsoleInputReader implements InputReader {

	private final Console console;

	/**
	 * Create a new {@link ConsoleInputReader} instance.
	 * @param console the system console
	 */
	public ConsoleInputReader(Console console) {
		this.console = console;
	}

	@Override
	public String readInput() {
		return this.console.readLine();
	}

	@Override
	public String readInput(String prompt) {
		return this.console.readLine(prompt);
	}

	@Override
	public char[] readPassword() {
		return this.console.readPassword();
	}

	@Override
	public char[] readPassword(String prompt) {
		return this.console.readPassword(prompt);
	}

}
