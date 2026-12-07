/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests for ArrayTableModel.
 *
 * @author Eric Bottard
 */
class ArrayTableModelTest {

	@Test
	void testValid() {
		TableModel model = new ArrayTableModel(new String[][] { { "a", "b" }, { "c", "d" } });
		assertThat(model.getColumnCount()).isEqualTo(2);
		assertThat(model.getRowCount()).isEqualTo(2);
		assertThat(model.getValue(0, 1)).isEqualTo("b");
	}

	@Test
	void testEmpty() {
		TableModel model = new ArrayTableModel(new String[][] {});
		assertThat(model.getColumnCount()).isZero();
		assertThat(model.getRowCount()).isZero();
	}

	@Test
	void testInvalidDimensions() {
		assertThatThrownBy(() -> new ArrayTableModel(new String[][] { { "a", "b" }, { "c", "d", "e" } }))
			.isInstanceOf(IllegalArgumentException.class);
	}

}
