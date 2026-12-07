/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * A strategy interface for performing text alignment.
 *
 * @author Eric Bottard
 */
public interface Aligner {

	/**
	 * Perform text alignment, returning a String array that MUST contain
	 * {@code cellHeight} lines, each of which MUST be {@code cellWidth} chars in length.
	 *
	 * <p>
	 * Input array is guaranteed to contain lines that have length equal to
	 * {@code cellWidth}. There is no guarantee on the input number of lines though.
	 * </p>
	 * @param text the text to align
	 * @param cellWidth the width of of the table cell
	 * @param cellHeight the height of the table cell
	 * @return the aligned text, in a {@code cellHeight} element array
	 */
	String[] align(String[] text, int cellWidth, int cellHeight);

}
