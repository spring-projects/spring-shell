/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

/**
 * This is used to specify where some components of a Table may be applied.
 *
 * <p>
 * Some commonly used matchers can be created <i>via</i> {@link CellMatchers}.
 * </p>
 *
 * @author Eric Bottard
 */
public interface CellMatcher {

	/**
	 * @return whether a given cell of the table should match.
	 * @param row the row being tested.
	 * @param column the column being tested
	 * @param model the data model of the table
	 */
	public boolean matches(int row, int column, TableModel model);

}
