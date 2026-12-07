/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests related to rendering Maps.
 *
 * @author Eric Bottard
 */
class KeyValueRenderingTests extends AbstractTestWithSample {

	@Test
	void testRenderConstrained() throws IOException {
		Map<String, String> values = new LinkedHashMap<>();
		values.put("a", "b");
		values.put("long-key", "c");
		values.put("d", "long-value");
		TableModel model = new ArrayTableModel(new Object[][] { { "Thing", "Properties" }, { "Something", values } });
		TableBuilder tableBuilder = new TableBuilder(model).addHeaderAndVerticalsBorders(BorderStyle.fancy_light);
		Tables.configureKeyValueRendering(tableBuilder, " = ");
		Table table = tableBuilder.build();
		String result = table.render(10);
		assertThat(result).isEqualTo(sample());
	}

	@Test
	void testRenderUnconstrained() throws IOException {
		Map<String, String> values = new LinkedHashMap<>();
		values.put("a", "b");
		values.put("long-key", "c");
		values.put("d", "long-value");
		TableModel model = new ArrayTableModel(new Object[][] { { "Thing", "Properties" }, { "Something", values } });
		TableBuilder tableBuilder = new TableBuilder(model).addHeaderAndVerticalsBorders(BorderStyle.fancy_light);
		Tables.configureKeyValueRendering(tableBuilder, " = ");
		Table table = tableBuilder.build();
		String result = table.render(80);
		assertThat(result).isEqualTo(sample());
	}

}
