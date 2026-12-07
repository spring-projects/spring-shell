/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

/**
 * Interface for parsing input for a {@link Command}. A command is always identified by a
 * set of words like {@code command subcommand1 subcommand2} and where the remaining part
 * is expected to be a set of arguments and/or key/value pairs of options. The
 * {@link ParsedInput} API holds the parsed result.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 * @see ParsedInput
 */
public interface CommandParser {

	/**
	 * Parse raw input into a {@link ParsedInput}.
	 * @param input the raw input
	 * @return the parsed input
	 * @since 4.0.0
	 */
	ParsedInput parse(String input);

}
