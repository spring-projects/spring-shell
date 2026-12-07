/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import java.io.Console;
import java.io.PrintWriter;

import org.springframework.shell.core.command.CommandParser;
import org.springframework.shell.core.command.CommandRegistry;

/**
 * Interactive shell runner based on the JVM's system {@link Console}.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class SystemShellRunner extends InteractiveShellRunner {

	private final Console console;

	/**
	 * Create a new {@link SystemShellRunner} instance.
	 * @param inputProvider the console input provider
	 * @param commandParser the command parser
	 * @param commandRegistry the command registry
	 */
	public SystemShellRunner(ConsoleInputProvider inputProvider, CommandParser commandParser,
			CommandRegistry commandRegistry) {
		super(inputProvider, commandParser, commandRegistry);
		this.console = inputProvider.getConsole();
	}

	@Override
	public void print(String message) {
		try (PrintWriter outputWriter = this.console.writer()) {
			outputWriter.println(message);
		}
	}

	@Override
	public void flush() {
		if (this.console != null) {
			this.console.flush();
		}
	}

	@Override
	public PrintWriter getWriter() {
		return this.console.writer();
	}

	@Override
	public InputReader getReader() {
		return new ConsoleInputReader(this.console);
	}

}
