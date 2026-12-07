/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests for TableModelBuilder.
 *
 * @author Eric Bottard
 */
class TableModelBuilderTests {

	@Test
	void emptyModel() {
		TableModelBuilder<Number> builder = new TableModelBuilder<>();
		TableModel model = builder.build();
		assertThat(model.getColumnCount()).isZero();
		assertThat(model.getColumnCount()).isZero();
	}

	@Test
	void testFrozen() {
		assertThatThrownBy(() -> {
			TableModelBuilder<Number> builder = new TableModelBuilder<>();
			builder.addRow().addValue(5);
			builder.build();
			builder.addRow();
		}).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void testAddingTooManyValues() {
		assertThatThrownBy(() -> {
			TableModelBuilder<Number> builder = new TableModelBuilder<>();
			builder.addRow().addValue(5);
			builder.addRow().addValue(1).addValue(2);
			builder.build();
		}).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void testAddingLessValues() {
		assertThatThrownBy(() -> {
			TableModelBuilder<Number> builder = new TableModelBuilder<>();
			builder.addRow().addValue(1).addValue(2);
			builder.addRow().addValue(5);
			builder.addRow();
			builder.build();
		}).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void simpleBuild() {
		TableModelBuilder<Number> builder = new TableModelBuilder<>();
		builder.addRow().addValue(7).addValue(2).addRow().addValue(3).addValue(5.5).addRow().addValue(1).addValue(4);

		TableModel model = builder.build();
		assertThat(model.getColumnCount()).isEqualTo(2);
		assertThat(model.getRowCount()).isEqualTo(3);
		assertThat(model.getValue(1, 1)).isEqualTo(5.5);
	}

}
