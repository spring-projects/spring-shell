/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * A SizeConstraints implementation that is tailored to rendering a series of
 * {@literal key = value} pairs. Computes extents so that equal signs (or any other
 * configurable delimiter) line up vertically.
 *
 * @author Eric Bottard
 */
public class KeyValueSizeConstraints implements SizeConstraints {

	private final String delimiter;

	public KeyValueSizeConstraints(String delimiter) {
		this.delimiter = delimiter;
	}

	private static String leftTrim(String raw) {
		int start = 0;
		int length = raw.length();
		while (start < length && raw.charAt(start) == ' ') {
			start++;
		}
		return raw.substring(start);
	}

	private static String rightTrim(String raw) {
		int end = raw.length();
		while (end > 0 && raw.charAt(end - 1) == ' ') {
			end--;
		}
		return raw.substring(0, end);
	}

	@Override
	public Extent width(String[] raw, int tableWidth, int nbColumns) {

		// We need to make sure we take care of the case where we have
		// k = long-value
		// long-key = v
		// as the real maximal extent is size(long-key) + size( = ) + size(long-value)

		// The minimal extent in the example above is size(long-value)

		int maxLeft = 0;
		int maxRight = 0;
		int min = 0;
		for (String line : raw) {
			String lineToConsider = line.trim();
			int offset = lineToConsider.indexOf(delimiter);

			if (offset != -1) {
				// Compute minimal case (line can be split, decide where to put the
				// delimiter)
				String minimalLeftPart = lineToConsider.substring(0, offset).trim();
				String minimalRightPart = lineToConsider.substring(offset + delimiter.length()).trim();
				int left = minimalLeftPart.length();
				int right = minimalRightPart.length();
				int case1 = Math.max(left, right + leftTrim(delimiter).length());
				int case2 = Math.max(left + rightTrim(delimiter).length(), right);
				int bestMin = Math.min(case1, case2);
				min = Math.max(min, bestMin);

				// Compute maximal case (sum of worst case on left and right)
				maxLeft = Math.max(maxLeft, offset);
				int after = lineToConsider.length() - offset - delimiter.length();
				maxRight = Math.max(maxRight, after);
			}
			else {
				min = Math.max(min, lineToConsider.length());
			}

		}

		return new Extent(min, maxLeft + delimiter.length() + maxRight);
	}

}
