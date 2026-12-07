/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.support.search;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SearchMatchTests {

	@Test
	void testAlgoType() {
		SearchMatch searchMatch = SearchMatch.builder().caseSensitive(true).normalize(true).forward(true).build();
		assertThat(searchMatch).isNotNull();
		SearchMatchResult result;

		result = searchMatch.match("fake", "fake");
		assertThat(result.getAlgorithm()).isInstanceOf(FuzzyMatchV2SearchMatchAlgorithm.class);

		result = searchMatch.match("fake", "'fake");
		assertThat(result.getAlgorithm()).isInstanceOf(ExactMatchNaiveSearchMatchAlgorithm.class);
	}

}
