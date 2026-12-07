/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jline.utils.AttributedString;

/**
 * An horizontal alignment strategy that allows alignment to the left, center or right.
 *
 * @author Eric Bottard
 * @author Mahmoud Ben Hassine
 */
public enum SimpleHorizontalAligner implements Aligner {

	left, center, right;

	@Override
	public String[] align(String[] text, int cellWidth, int cellHeight) {
		String[] result = new String[cellHeight];
		for (int i = 0; i < cellHeight; i++) {
			String line = (i < text.length && text[i] != null) ? text[i].trim() : "";

			int paddingToDistribute = cellWidth - AttributedString.fromAnsi(line).columnLength();

			int padLeft;
			int padRight;

			switch (this) {
				case center: {
					int carry = paddingToDistribute % 2;
					paddingToDistribute = paddingToDistribute - carry;
					padLeft = padRight = paddingToDistribute / 2;
					padRight += carry;
					break;
				}
				case right: {
					padLeft = paddingToDistribute;
					padRight = 0;
					break;
				}
				case left: {
					padLeft = 0;
					padRight = paddingToDistribute;
					break;
				}
				default:
					throw new AssertionError();
			}
			StringBuilder sb = new StringBuilder(cellWidth);
			for (int j = 0; j < padLeft; j++) {
				sb.append(' ');
			}
			sb.append(line);
			for (int j = 0; j < padRight; j++) {
				sb.append(' ');
			}

			result[i] = sb.toString();
		}
		return result;
	}

}
