/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.util.Arrays;

import org.springframework.util.Assert;

/**
 * A decorator Aligner that checks the Aligner invariants contract, useful for debugging.
 *
 * @author Eric Bottard
 */
public class DebugAligner implements Aligner {

	private final Aligner delegate;

	public DebugAligner(Aligner delegate) {
		this.delegate = delegate;
	}

	@Override
	public String[] align(String[] text, int cellWidth, int cellHeight) {
		String[] result = delegate.align(text, cellWidth, cellHeight);
		Assert.isTrue(result.length == cellHeight, String.format("%s had the wrong number of lines (%d), expected %d",
				Arrays.asList(result), result.length, cellHeight));
		for (String s : result) {
			Assert.isTrue(s.length() == cellWidth,
					String.format("'%s' had wrong length (%d), expected %d", s, s.length(), cellWidth));
		}
		return result;
	}

}
