/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jspecify.annotations.Nullable;

/**
 * Abstracts away the contract a {@link Table} will use to retrieve tabular data.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public abstract class TableModel {

	/**
	 * @return the number of rows that can be queried. Values between 0 and
	 * {@code rowCount-1} inclusive are valid values.
	 */
	public abstract int getRowCount();

	/**
	 * @return the number of columns that can be queried. Values between 0 and
	 * {@code columnCount-1} inclusive are valid values.
	 */
	public abstract int getColumnCount();

	/**
	 * @return the data value to be displayed at a given row and column, which may be
	 * null.
	 * @param row the row that is being queried
	 * @param column the column that is being queried
	 */
	public abstract @Nullable Object getValue(int row, int column);

	/**
	 * @return a transposed view of this model, where rows become columns and vice-versa.
	 */
	public TableModel transpose() {
		return new TableModel() {
			@Override
			public int getRowCount() {
				return TableModel.this.getColumnCount();
			}

			@Override
			public int getColumnCount() {
				return TableModel.this.getRowCount();
			}

			@Override
			public @Nullable Object getValue(int row, int column) {
				return TableModel.this.getValue(column, row);
			}
		};
	}

}
