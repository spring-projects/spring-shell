/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.util.Arrays;

/**
 * Alignment strategy that allows simple vertical alignment to top, middle or bottom.
 *
 * @author Eric Bottard
 */
public enum SimpleVerticalAligner implements Aligner {

	top, middle, bottom;

	@Override
	public String[] align(String[] text, int cellWidth, int cellHeight) {
		String[] result = new String[cellHeight];
		int blanksBefore = 0;
		int blanksAfter = 0;
		boolean atLeastOneNonEmptyRow = false;
		for (int row = 0; row < text.length; row++) {
			if (text[row] == null || text[row].trim().equals("")) {
				blanksBefore++;
			}
			else {
				atLeastOneNonEmptyRow = true;
				break;
			}
		}
		// In case of full blank, don't count blank rows twice
		if (atLeastOneNonEmptyRow) {
			for (int row = text.length - 1; row >= 0; row--) {
				if (text[row] == null || text[row].trim().equals("")) {
					blanksAfter++;
				}
				else {
					break;
				}
			}
		}
		String filler = spaces(cellWidth);

		int padBefore;
		int padAfter;
		int nonBlankLines = text.length - blanksAfter - blanksBefore;
		int paddingToDistribute = cellHeight - nonBlankLines;

		switch (this) {
			case middle: {
				int carry = paddingToDistribute % 2;
				paddingToDistribute = paddingToDistribute - carry;
				padBefore = padAfter = paddingToDistribute / 2;
				padAfter += carry;
				break;
			}
			case bottom: {
				padBefore = paddingToDistribute;
				padAfter = 0;
				break;
			}
			case top: {
				padBefore = 0;
				padAfter = paddingToDistribute;
				break;
			}
			default:
				throw new AssertionError();
		}

		Arrays.fill(result, 0, padBefore, filler);
		System.arraycopy(text, blanksBefore, result, padBefore, nonBlankLines);
		Arrays.fill(result, result.length - padAfter, result.length, filler);

		return result;
	}

	private String spaces(int width) {
		char[] data = new char[width];
		Arrays.fill(data, ' ');
		return new String(data);
	}

}
