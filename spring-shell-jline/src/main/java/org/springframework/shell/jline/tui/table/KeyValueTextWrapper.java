/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.util.ArrayList;
import java.util.List;

/**
 * A TextWrapper implementation tailored for key-value rendering (working in concert with
 * {@link KeyValueSizeConstraints}, {@link KeyValueHorizontalAligner}), that tries its
 * best to vertically align some delimiter character (default '=').
 */
public class KeyValueTextWrapper implements TextWrapper {

	private final String delimiter;

	public KeyValueTextWrapper() {
		this("=");
	}

	public KeyValueTextWrapper(String delimiter) {
		this.delimiter = delimiter;
	}

	@Override
	public String[] wrap(String[] original, int columnWidth) {
		List<String> result = new ArrayList<String>();
		for (String line : original) {
			line = line.trim();
			while (line.length() > columnWidth) {
				int cut = line.lastIndexOf(delimiter, columnWidth);
				if (cut == -1) {
					cut = columnWidth;
				}
				else if (cut + delimiter.length() <= columnWidth) {
					cut = cut + delimiter.length();
				}
				result.add(rightPad(line.substring(0, cut), columnWidth));
				line = line.substring(cut).trim();
			}
			if (line.length() > 0) {
				result.add(rightPad(line, columnWidth));
			}
		}
		return result.toArray(new String[result.size()]);
	}

	private String rightPad(String raw, int width) {
		StringBuilder result = new StringBuilder(raw);
		for (int i = raw.length(); i < width; i++) {
			result.append(' ');
		}
		return result.toString();
	}

}
