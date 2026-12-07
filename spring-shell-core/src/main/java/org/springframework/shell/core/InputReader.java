/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

/**
 * Interface for reading input from the user.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public interface InputReader {

	/**
	 * Read a line of input from the user.
	 * @return the input line
	 * @throws Exception if an error occurs while reading input
	 */
	default String readInput() throws Exception {
		return readInput("");
	}

	/**
	 * Read a line of input from the user with a prompt.
	 * @param prompt the prompt to display to the user
	 * @return the input line
	 * @throws Exception if an error occurs while reading input
	 */
	default String readInput(String prompt) throws Exception {
		throw new UnsupportedOperationException("readInput with prompt not implemented");
	}

	/**
	 * Read a password from the user.
	 * @return the password as a character array
	 * @throws Exception if an error occurs while reading the password
	 */
	default char[] readPassword() throws Exception {
		return readPassword("");
	}

	/**
	 * Read a password from the user with a prompt.
	 * @param prompt the prompt to display to the user
	 * @return the password as a character array
	 * @throws Exception if an error occurs while reading the password
	 */
	default char[] readPassword(String prompt) throws Exception {
		throw new UnsupportedOperationException("readPassword with prompt not implemented");
	}

}
