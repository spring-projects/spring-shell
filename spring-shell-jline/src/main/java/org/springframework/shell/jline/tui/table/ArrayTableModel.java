/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jspecify.annotations.Nullable;
import org.springframework.util.Assert;

/**
 * A TableModel backed by a row-first array.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public class ArrayTableModel extends TableModel {

	private Object[][] data;

	public ArrayTableModel(Object[][] data) {
		this.data = data;
		int width = data.length > 0 ? data[0].length : 0;
		for (int row = 0; row < data.length; row++) {
			Assert.isTrue(width == data[row].length, "All rows of array data must be of same length");
		}
	}

	public int getRowCount() {
		return data.length;
	}

	public int getColumnCount() {
		return data.length > 0 ? data[0].length : 0;
	}

	public @Nullable Object getValue(int row, int column) {
		return data[row][column];
	}

}
