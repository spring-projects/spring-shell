/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test;

import java.util.Arrays;
import java.util.List;

import org.assertj.core.api.AssertProvider;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class ShellScreenAssertTests {

	public static final List<String> LINES1 = Arrays.asList("line1", "line2");

	@Test
	void assertContainsTextShouldContain() {
		assertThat(forScreen(ShellScreen.of(LINES1))).containsText("line1");
	}

	@Test
	void assertContainsTextShouldThrow() {
		assertThatExceptionOfType(AssertionError.class)
			.isThrownBy(() -> assertThat(forScreen(ShellScreen.of(LINES1))).containsText("linex"));
	}

	private AssertProvider<ShellScreenAssert> forScreen(ShellScreen screen) {
		return () -> new ShellScreenAssert(screen);
	}

}
