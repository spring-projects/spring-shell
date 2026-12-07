/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import org.springframework.shell.jline.tui.component.PathSearch.PathSearchContext;
import org.springframework.shell.jline.tui.style.PartsText;
import org.springframework.shell.jline.tui.style.PartsText.PartText;

import static org.assertj.core.api.Assertions.assertThat;

class PathSearchTests {

	static Stream<Arguments> testParts() {
		return Stream.of(Arguments.of("0", new int[] { 0 }, List.of(PartText.of("0", true))),
				Arguments.of("01", new int[] { 0, 1 }, List.of(PartText.of("0", true), PartText.of("1", true))),
				Arguments.of("012", new int[] { 0, 1, 2 },
						List.of(PartText.of("0", true), PartText.of("1", true), PartText.of("2", true))),
				Arguments.of("0123456789", new int[0], List.of(PartText.of("0123456789", false))),
				Arguments.of("0123456789", new int[] { 0 },
						List.of(PartText.of("0", true), PartText.of("123456789", false))),
				Arguments.of("0123456789", new int[] { 1 },
						List.of(PartText.of("0", false), PartText.of("1", true), PartText.of("23456789", false))),
				Arguments.of("0123456789", new int[] { 9 },
						List.of(PartText.of("012345678", false), PartText.of("9", true))),
				Arguments.of("0123456789", new int[] { 2, 5 },
						List.of(PartText.of("01", false), PartText.of("2", true), PartText.of("34", false),
								PartText.of("5", true), PartText.of("6789", false))),
				Arguments.of("0123456789", new int[] { 2, 3 },
						List.of(PartText.of("01", false), PartText.of("2", true), PartText.of("3", true),
								PartText.of("456789", false))),
				Arguments.of("0123456789", new int[] { 8, 9 },
						List.of(PartText.of("01234567", false), PartText.of("8", true), PartText.of("9", true))));
	}

	@ParameterizedTest
	@MethodSource
	void testParts(String text, int[] positions, List<PartText> parts) {
		PartsText partsText = PathSearchContext.ofPositions(text, positions);
		List<PartText> res = partsText.getParts();
		assertThat(res).hasSize(parts.size());
		for (int i = 0; i < parts.size(); i++) {
			assertThat(res.get(i).getText()).isEqualTo(parts.get(i).getText());
			assertThat(res.get(i).isMatch()).isEqualTo(parts.get(i).isMatch());
		}
	}

}
