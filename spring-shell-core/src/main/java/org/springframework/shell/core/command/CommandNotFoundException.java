/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

/**
 * Exception to signal that a command could be mapped to user input
 *
 * @author Piotr Olaszewski
 */
public class CommandNotFoundException extends RuntimeException {

	private final String commandName;

	public CommandNotFoundException(String commandName) {
		this.commandName = commandName;
	}

	public String getCommandName() {
		return commandName;
	}

}
