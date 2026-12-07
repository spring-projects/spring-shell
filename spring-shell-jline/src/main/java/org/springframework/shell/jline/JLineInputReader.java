/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline;

import org.jline.reader.LineReader;

import org.springframework.shell.core.InputReader;

/**
 * Implementation of {@link InputReader} that reads input using JLine's
 * {@link LineReader}.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class JLineInputReader implements InputReader {

	private final LineReader lineReader;

	/**
	 * Create a new {@link JLineInputReader} instance.
	 * @param lineReader the JLine line reader
	 */
	public JLineInputReader(LineReader lineReader) {
		this.lineReader = lineReader;
	}

	@Override
	public String readInput() {
		return lineReader.readLine();
	}

	@Override
	public String readInput(String prompt) {
		return lineReader.readLine(prompt);
	}

	@Override
	public char[] readPassword() {
		return lineReader.readLine('*').toCharArray();
	}

	@Override
	public char[] readPassword(String prompt) {
		return lineReader.readLine(prompt, '*').toCharArray();
	}

}
