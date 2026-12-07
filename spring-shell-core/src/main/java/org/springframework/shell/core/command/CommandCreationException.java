/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

/**
 * Exception to report that a command in not well-defined.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class CommandCreationException extends RuntimeException {

	public CommandCreationException(String message) {
		super(message);
	}

	public CommandCreationException(String message, Throwable cause) {
		super(message, cause);
	}

}
