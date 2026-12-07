/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * A sizing strategy that will impose the longest line width on cells.
 *
 * @author Eric Bottard
 */
public class NoWrapSizeConstraints implements SizeConstraints {

	@Override
	public Extent width(String[] raw, int tableWidth, int nbColumns) {
		int max = 0;
		for (String line : raw) {
			max = Math.max(max, line.length());
		}
		return new Extent(max, max);
	}

}
