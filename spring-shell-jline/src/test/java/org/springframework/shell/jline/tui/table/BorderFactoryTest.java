/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.shell.jline.tui.table.BorderStyle.fancy_double;

/**
 * Tests for convenience borders factory.
 *
 * @author Eric Bottard
 */
class BorderFactoryTest extends AbstractTestWithSample {

	@Test
	void testOutlineBorder() throws IOException {
		TableModel model = generate(3, 3);
		Table table = new TableBuilder(model).addOutlineBorder(fancy_double).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testFullBorder() throws IOException {
		TableModel model = generate(3, 3);
		Table table = new TableBuilder(model).addFullBorder(fancy_double).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testHeaderBorder() throws IOException {
		TableModel model = generate(3, 3);
		Table table = new TableBuilder(model).addHeaderBorder(fancy_double).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testHeaderAndVerticalsBorder() throws IOException {
		TableModel model = generate(3, 3);
		Table table = new TableBuilder(model).addHeaderAndVerticalsBorders(fancy_double).build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

}
