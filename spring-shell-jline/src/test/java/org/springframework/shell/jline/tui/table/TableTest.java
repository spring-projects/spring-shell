/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.shell.jline.tui.table.SimpleHorizontalAligner.*;
import static org.springframework.shell.jline.tui.table.SimpleVerticalAligner.*;

import java.io.IOException;

/**
 * Tests for Table rendering.
 *
 * @author Eric Bottard
 */
class TableTest extends AbstractTestWithSample {

	@Test
	void testEmptyModel() {
		TableModel model = new ArrayTableModel(new Object[0][0]);
		Table table = new TableBuilder(model).build();
		String result = table.render(80);
		assertThat(result).isEmpty();
	}

	@Test
	void testPreformattedModel() {
		TableModel model = generate(2, 2);
		Table table = new TableBuilder(model).build();
		String result = table.render(80);
		assertThat(result).isEqualTo("ab\ncd\n");
	}

	@Test
	void testExpandingColumns() throws IOException {
		TableModel model = new ArrayTableModel(new String[][] { { "a", "b" }, { "ccc", "d" } });
		Table table = new TableBuilder(model).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testRightAlignment() throws IOException {
		TableModel model = new ArrayTableModel(new String[][] { { "a\na\na", "bbb" }, { "ccc", "d" } });
		Table table = new TableBuilder(model).on(CellMatchers.column(1)).addAligner(right).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testVerticalAlignment() throws IOException {
		TableModel model = new ArrayTableModel(new String[][] { { "a\na\na", "bbb" }, { "ccc", "d" } });
		Table table = new TableBuilder(model).on(CellMatchers.row(0)).addAligner(middle).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testAutoWrapping() throws IOException {
		TableModel model = new ArrayTableModel(new String[][] { { "this is a long line", "bbb" }, { "ccc", "d" } });
		Table table = new TableBuilder(model).build();
		String result = table.render(10);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testOverflow() throws IOException {
		TableModel model = new ArrayTableModel(new String[][] { { "this is a long line", "bbb" }, { "ccc", "d" } });
		Table table = new TableBuilder(model).build();
		String result = table.render(3);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testEmptyCellsVerticalAligner() {
		TableModel model = new ArrayTableModel(new String[][] { { "a", "b" }, { null, null } });
		Table table = new TableBuilder(model).on(CellMatchers.table()).addAligner(SimpleVerticalAligner.middle).build();
		table.render(3);
	}

}
