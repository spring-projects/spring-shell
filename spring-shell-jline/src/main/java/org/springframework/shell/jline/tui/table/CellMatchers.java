/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * Contains factory methods for commonly used {@link CellMatcher}s.
 *
 * @author Eric Bottard
 */
public class CellMatchers {

	/**
	 * @return a matcher that applies to every cell of the table.
	 */
	public static CellMatcher table() {
		return new CellMatcher() {
			public boolean matches(int row, int column, TableModel model) {
				return true;
			}
		};
	}

	/**
	 * @return a matcher that applies to every cell of some column of the table.
	 * @param col the column to select
	 */
	public static CellMatcher column(final int col) {
		return new CellMatcher() {
			public boolean matches(int row, int column, TableModel model) {
				return col == column;
			}
		};
	}

	/**
	 * @return a matcher that applies to every cell of some row of the table.
	 * @param theRow the row to select
	 */
	public static CellMatcher row(final int theRow) {
		return new CellMatcher() {
			public boolean matches(int row, int column, TableModel model) {
				return theRow == row;
			}
		};
	}

	/**
	 * @param theRow the row to select
	 * @param col the column to select
	 * @return a matcher that applies to exactly one cell of the table, identified by its
	 * row and colum.
	 */
	public static CellMatcher at(final int theRow, final int col) {
		return new CellMatcher() {
			@Override
			public boolean matches(int row, int column, TableModel model) {
				return row == theRow && column == col;
			}
		};
	}

	/**
	 * @param clazz the type that cells should contain
	 * @return a matcher that matches cells whose content is of a certain type
	 */
	public static CellMatcher ofType(final Class<?> clazz) {
		return new CellMatcher() {
			@Override
			public boolean matches(int row, int column, TableModel model) {
				Object value = model.getValue(row, column);
				if (value == null) {
					return false;
				}
				else {
					return clazz.isAssignableFrom(value.getClass());
				}
			}
		};
	}

}
