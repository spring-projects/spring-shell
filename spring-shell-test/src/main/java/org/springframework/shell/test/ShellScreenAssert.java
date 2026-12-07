/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test;

import java.util.List;

import org.assertj.core.api.AbstractAssert;

/**
 * Asserts for {@link ShellScreen}.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
public class ShellScreenAssert extends AbstractAssert<ShellScreenAssert, ShellScreen> {

	public ShellScreenAssert(ShellScreen actual) {
		super(actual, ShellScreenAssert.class);
	}

	/**
	 * Verifies that text if found in a screen.
	 * @param text the text to look for
	 * @return this assertion object
	 */
	public ShellScreenAssert containsText(String text) {
		isNotNull();
		List<String> lines = actual.lines();
		boolean match = lines.stream().anyMatch(n -> n.contains(text));
		if (!match) {
			failWithMessage("Expected to find %s in screen but was %s", text, String.join("\n", lines));
		}
		return this;
	}

}
