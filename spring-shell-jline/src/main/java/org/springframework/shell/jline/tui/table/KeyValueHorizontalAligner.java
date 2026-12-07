/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * A text alignment strategy that aligns text horizontally so that all instances of some
 * special character(s) line up perfectly in a column.
 *
 * <p>
 * Typically used to render numbers which may or may not have a decimal point, or series
 * of key-value pairs
 * </p>
 *
 * @author Eric Bottard
 */
public class KeyValueHorizontalAligner implements Aligner {

	private final String delimiter;

	public KeyValueHorizontalAligner(String delimiter) {
		this.delimiter = delimiter;
	}

	@Override
	public String[] align(String[] text, int cellWidth, int cellHeight) {

		String[] result = new String[cellHeight];
		int alignOffset = 0;
		for (String line : text) {
			alignOffset = Math.max(alignOffset, line.trim().indexOf(delimiter));
		}
		int i = 0;
		for (String line : text) {
			String trimmed = line.trim();
			int offset = trimmed.indexOf(delimiter);
			if (offset >= 0) {
				// It is possible that aligning would trigger overflow
				// Make sure not to
				int offsetToUse = Math.min(alignOffset - offset, cellWidth - trimmed.length());
				result[i++] = pad(offsetToUse, cellWidth - trimmed.length() - offsetToUse, trimmed);
			}
			else {
				result[i++] = pad(0, cellWidth - line.length(), line);
			}

		}
		return result;
	}

	private String pad(int left, int right, String original) {
		StringBuilder sb = new StringBuilder(left + original.length() + right);
		for (int i = 0; i < left; i++) {
			sb.append(' ');
		}
		sb.append(original);
		for (int i = 0; i < right; i++) {
			sb.append(' ');
		}
		return sb.toString();
	}

}
