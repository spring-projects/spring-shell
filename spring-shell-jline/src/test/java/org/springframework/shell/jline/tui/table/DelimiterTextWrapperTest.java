/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for DelimiterTextWrapper.
 *
 * @author Eric Bottard
 */
class DelimiterTextWrapperTest {

	private final TextWrapper wrapper = new DelimiterTextWrapper();

	@Test
	void testNoWordSplit() {
		String[] text = new String[] { "the quick brown fox jumps over the lazy dog." };
		assertThat(wrapper.wrap(text, 10)).containsExactly("the quick ", "brown fox ", "jumps over", "the lazy  ",
				"dog.      ");
	}

	@Test
	void testWordSplit() {
		String[] text = new String[] { "the quick brown fox jumps over the lazy dog." };
		assertThat(wrapper.wrap(text, 4)).containsExactly("the ", "quic", "k   ", "brow", "n   ", "fox ", "jump",
				"s   ", "over", "the ", "lazy", "dog.");
	}

}
