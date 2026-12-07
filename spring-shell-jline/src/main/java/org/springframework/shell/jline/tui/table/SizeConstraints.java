/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.springframework.util.Assert;

/**
 * Strategy for computing the dimensions of a table cell.
 *
 * @author Eric Bottard
 */
public interface SizeConstraints {

	/**
	 * @return the minimum and maximum width of the cell, given its raw content.
	 * @param raw the raw String representation of the cell contents (may be reformatted
	 * later, eg wrapped)
	 * @param tableWidth the whole available width for the table
	 * @param nbColumns the number of columns in the table
	 */
	Extent width(String[] raw, int tableWidth, int nbColumns);

	/**
	 * Holds both a minimum and maximum width.
	 *
	 * @author Eric Bottard
	 */
	class Extent {

		public final int min;

		public final int max;

		public Extent(int min, int max) {
			Assert.isTrue(min <= max, "min must be less than max");
			Assert.isTrue(0 <= min, "min and max must be positive");
			this.min = min;
			this.max = max;
		}

	}

}
