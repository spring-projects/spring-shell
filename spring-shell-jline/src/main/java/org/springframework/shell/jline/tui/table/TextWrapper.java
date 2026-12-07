/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * A strategy for applying text wrapping/cropping given a cell width.
 *
 * @author Eric Bottard
 */
public interface TextWrapper {

	/**
	 * @return a list of lines where each line length MUST be equal to {@code columnWidth}
	 * (padding with spaces if appropriate). There is no constraint on the number of lines
	 * returned however (typically, will be greater than the input number if wrapping
	 * occurred).
	 * @param original the text in its original form
	 * @param columnWidth the width to conform to
	 */
	String[] wrap(String[] original, int columnWidth);

}
