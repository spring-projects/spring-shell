/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.context;

import java.util.AbstractMap;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ComponentContextTests {

	@Test
	@SuppressWarnings("unused")
	void testBasics() {
		ComponentContext<?> context = ComponentContext.empty();
		assertThat(context.stream()).isEmpty();

		context.put("foo", "bar");

		assertThat(context.stream()).containsExactlyInAnyOrder(new AbstractMap.SimpleEntry<>("foo", "bar"));

		String foo = context.get("foo");
		assertThat(foo).isEqualTo("bar");
		assertThatThrownBy(() -> {
			Integer unused = context.get("foo");
		}).isInstanceOf(ClassCastException.class);

		assertThat(context.get("foo", String.class)).isEqualTo("bar");
		assertThatThrownBy(() -> context.get("foo", Integer.class)).isInstanceOf(IllegalArgumentException.class);
	}

}
