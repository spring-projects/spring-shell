/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.support.search;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class NormalizeTests {

	@Test
	void testNormalizeMap() {
		assertThat(Normalize.normalized).containsEntry('á', 'a').containsEntry('ự', 'u');
	}

	@Test
	void testNormalizeFunction() {
		assertThat(Normalize.normalizeRunes("abcáự")).isEqualTo("abcau");
	}

}
