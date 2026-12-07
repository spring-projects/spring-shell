/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

/**
 * Record representing the exit status of a command.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public record ExitStatus(int code, String description) {

	public static ExitStatus OK = new ExitStatus(0, "OK");

	public static ExitStatus EXECUTION_ERROR = new ExitStatus(-1, "EXECUTION_ERROR");

	public static ExitStatus USAGE_ERROR = new ExitStatus(-2, "USAGE_ERROR");

	public static ExitStatus AVAILABILITY_ERROR = new ExitStatus(-3, "AVAILABILITY_ERROR");

}