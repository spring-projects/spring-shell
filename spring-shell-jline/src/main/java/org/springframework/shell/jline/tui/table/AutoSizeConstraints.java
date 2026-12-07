/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jline.utils.AttributedString;

/**
 * A SizeConstraints implementation that splits lines at space boundaries and returns an
 * extent with minimal and maximal width requirements.
 *
 * @author Eric Bottard
 * @author Mahmoud Ben Hassine
 */
public class AutoSizeConstraints implements SizeConstraints {

	@Override
	public Extent width(String[] raw, int tableWidth, int nbColumns) {
		int max = 0;
		int min = 0;
		for (String line : raw) {
			String[] words = line.split(" ");
			for (String word : words) {
				min = Math.max(min, AttributedString.fromAnsi(word).columnLength());
			}
			max = Math.max(max, AttributedString.fromAnsi(line).columnLength());
		}
		return new Extent(min, max);
	}

}
