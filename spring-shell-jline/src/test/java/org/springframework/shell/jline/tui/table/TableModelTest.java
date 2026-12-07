/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for TableModel.
 *
 * @author Eric Bottard
 */
class TableModelTest {

	@Test
	void testTranspose() {
		TableModel model = new ArrayTableModel(new String[][] { { "a", "b", "c" }, { "d", "e", "f" } });

		assertThat(model.transpose().getColumnCount()).isEqualTo(2);
		assertThat(model.transpose().getRowCount()).isEqualTo(3);
		assertThat(model.transpose().getValue(2, 1)).isEqualTo("f");
	}

}
