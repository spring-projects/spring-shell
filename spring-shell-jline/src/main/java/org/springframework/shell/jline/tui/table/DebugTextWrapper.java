/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.springframework.util.Assert;

/**
 * A TextWrapper that delegates to another but makes sure that the contract is not
 * violated.
 *
 * @author Eric Bottard
 */
public class DebugTextWrapper implements TextWrapper {

	private final TextWrapper delegate;

	public DebugTextWrapper(TextWrapper delegate) {
		this.delegate = delegate;
	}

	@Override
	public String[] wrap(String[] original, int columnWidth) {
		String[] result = delegate.wrap(original, columnWidth);
		for (String s : result) {
			Assert.isTrue(s.length() == columnWidth,
					String.format("'%s' has the wrong length (%d), expected %d", s, s.length(), columnWidth));
		}
		return result;
	}

}
