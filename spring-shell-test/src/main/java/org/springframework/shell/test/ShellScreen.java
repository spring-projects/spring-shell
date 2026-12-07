/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test;

import java.util.List;

/**
 * Interface representing a shell screen.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
public record ShellScreen(List<String> lines) {

	/**
	 * Get {@code ShellScreen} out of lines.
	 * @param lines the lines
	 * @return instance of shell screen
	 */
	static ShellScreen of(List<String> lines) {
		return new ShellScreen(lines);
	}

}