/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.util.Assert;

/**
 * Helper class to build a TableModel incrementally.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public class TableModelBuilder<T> {

	public static final int DEFAULT_ROW_CAPACITY = 3;

	private List<List<T>> rows = new ArrayList<List<T>>();

	private int previousRowSize = -1;

	private boolean frozen;

	public TableModelBuilder<T> addRow() {
		Assert.isTrue(!frozen, "TableModel has already been built, builder can't be altered anymore");
		int nbRows = rows.size();
		if (previousRowSize != -1) {
			int currentRowSize = rows.get(nbRows - 1).size();
			Assert.isTrue(currentRowSize == previousRowSize,
					"Can't switch to next row, as the current one does not have as many elements as the previous one");
		}
		if (rows.size() > 0) {
			previousRowSize = rows.get(0).size();
		}
		rows.add(new ArrayList<T>(previousRowSize == -1 ? DEFAULT_ROW_CAPACITY : previousRowSize));
		return this;
	}

	public TableModelBuilder<T> addValue(T value) {
		Assert.isTrue(!frozen, "TableModel has already been built, builder can't be altered anymore");
		if (previousRowSize != -1 && rows.get(rows.size() - 1).size() == previousRowSize) {
			throw new IllegalArgumentException("Can't add another value to current row");
		}
		rows.get(rows.size() - 1).add(value);
		return this;
	}

	public TableModel build() {
		frozen = true;
		return new TableModel() {
			@Override
			public int getRowCount() {
				return rows.size();
			}

			@Override
			public int getColumnCount() {
				return rows.isEmpty() ? 0 : rows.get(0).size();
			}

			@Override
			public @Nullable Object getValue(int row, int column) {
				return rows.get(row).get(column);
			}
		};

	}

}
