/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test;

import org.springframework.shell.core.InputReader;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.CommandExecutor;
import org.springframework.shell.core.command.CommandParser;
import org.springframework.shell.core.command.CommandRegistry;
import org.springframework.shell.core.command.ParsedInput;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * Client for shell session which can be used as a programmatic way to interact with a
 * shell application. In a typical test, it is required to send a command to the shell as
 * if a user typed it and then verify the shell output.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 */
public class ShellTestClient {

	private final CommandParser commandParser;

	private final CommandRegistry commandRegistry;

	private final CommandExecutor commandExecutor;

	/**
	 * Create a {@link ShellTestClient} using the given {@link CommandParser} and
	 * {@link CommandRegistry}.
	 * @param commandParser the command parser
	 * @param commandRegistry the command registry
	 */
	public ShellTestClient(CommandParser commandParser, CommandRegistry commandRegistry) {
		this.commandParser = commandParser;
		this.commandRegistry = commandRegistry;
		this.commandExecutor = new CommandExecutor(commandRegistry);
	}

	/**
	 * Execute a command and write its result to the shell screen.
	 * @param input the raw input command
	 * @return the shell screen after command execution
	 * @throws Exception if an error occurred during command execution
	 */
	public ShellScreen sendCommand(String input) throws Exception {
		return sendCommand(ShellInputProvider.providerFor(input).build());
	}

	/**
	 * Sends a command to the shell, processes user inputs or passwords as needed, and
	 * returns the resulting shell screen output.
	 * @param inputProvider a provider containing simulated user's command with inputs and
	 * passwords
	 * @return a {@code ShellScreen} object containing the output of the shell after
	 * command execution
	 * @throws Exception if an error occurs during the command execution
	 * @since 4.0.2
	 */
	public ShellScreen sendCommand(ShellInputProvider inputProvider) throws Exception {
		StringWriter stringWriter = new StringWriter();
		ParsedInput parsedInput = this.commandParser.parse(inputProvider.command());
		PrintWriter outputWriter = new PrintWriter(stringWriter);
		InputReader inputReader = new InputReader() {
			@Override
			public String readInput(String prompt) {
				outputWriter.print(prompt);
				String input = inputProvider.inputs().pollFirst();
				return input == null ? "" : input;
			}

			@Override
			public char[] readPassword(String prompt) {
				outputWriter.print(prompt);
				String password = inputProvider.passwords().pollFirst();
				return password == null ? new char[] {} : password.toCharArray();
			}
		};
		CommandContext commandContext = new CommandContext(parsedInput, this.commandRegistry, outputWriter,
				inputReader);
		this.commandExecutor.execute(commandContext);
		return ShellScreen.of(stringWriter.toString().lines().toList());
	}

}
