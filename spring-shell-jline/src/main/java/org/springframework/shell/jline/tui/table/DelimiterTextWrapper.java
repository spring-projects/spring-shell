/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.util.ArrayList;
import java.util.List;

/**
 * A Text wrapper that wraps at "word" boundaries. The default delimiter is the space
 * character.
 *
 * @author Eric Bottard
 */
public class DelimiterTextWrapper implements TextWrapper {

	private final char delimiter;

	public DelimiterTextWrapper() {
		this(' ');
	}

	public DelimiterTextWrapper(char delimiter) {
		this.delimiter = delimiter;
	}

	@Override
	public String[] wrap(String[] original, int columnWidth) {
		List<String> result = new ArrayList<String>(original.length);
		for (String line : original) {
			while (line.length() > columnWidth) {
				int split = line.lastIndexOf(delimiter, columnWidth);
				String toAdd = split == -1 ? line.substring(0, columnWidth) : line.substring(0, split);
				result.add(String.format("%-" + columnWidth + "s", toAdd));
				line = line.substring(split == -1 ? columnWidth : split + 1);
			}
			if (columnWidth > 0) {
				result.add(String.format("%-" + columnWidth + "s", line)); // right pad if
																			// necessary
			}
		}
		return result.toArray(new String[result.size()]);
	}

}
