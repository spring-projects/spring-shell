/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import java.io.*;

import org.jspecify.annotations.Nullable;
import org.springframework.util.StringUtils;

/**
 * An {@link InputProvider} that reads input from a file.
 * <p>
 * Supports backslashes at end of line to signal line continuation.
 * </p>
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 * @author Ezequiel Primon
 */
public class FileInputProvider implements InputProvider, AutoCloseable {

	private static final String BACKSLASH_AT_EOL_REGEX = "(.*)\\\\\\s*$";

	private final BufferedReader reader;

	/**
	 * Create a new {@link FileInputProvider} instance.
	 * @param file the file to read input from
	 * @throws FileNotFoundException if the file does not exist
	 */
	public FileInputProvider(File file) throws FileNotFoundException {
		this.reader = new BufferedReader(new FileReader(file));
	}

	/**
	 * Create a new {@link FileInputProvider} instance.
	 * @param reader the reader to read input from
	 * @since 4.0.4
	 */
	public FileInputProvider(Reader reader) {
		this.reader = new BufferedReader(reader);
	}

	@Override
	@Nullable public String readInput() throws IOException {
		StringBuilder sb = new StringBuilder();
		boolean continued;
		String line;
		do {
			line = reader.readLine();
			if (line == null) {
				break;
			}
			continued = line.matches(BACKSLASH_AT_EOL_REGEX);
			sb.append(line.replaceFirst(BACKSLASH_AT_EOL_REGEX, "$1 "));
		}
		while (continued);
		if (line == null) {
			return null;
		}
		else if (!StringUtils.hasLength(line) || isComment(line)) {
			return readInput();
		}
		else {
			return sb.toString();
		}
	}

	@Override
	public void close() throws IOException {
		reader.close();
	}

	private boolean isComment(String line) {
		return line.matches("\\s*//.*");
	}

}
