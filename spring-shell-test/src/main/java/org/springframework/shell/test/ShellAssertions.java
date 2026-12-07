/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test;

/**
 * Entry point for assertion methods for shell components.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
public class ShellAssertions {

	/**
	 * Creates an instance of {@link ShellScreenAssert}.
	 * @param actual the actual value
	 * @return the created assertion object
	 */
	public static ShellScreenAssert assertThat(ShellScreen actual) {
		return new ShellScreenAssert(actual);
	}

}
