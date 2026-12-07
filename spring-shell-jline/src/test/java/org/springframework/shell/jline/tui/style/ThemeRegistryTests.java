/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ThemeRegistryTests {

	@Test
	void test() {
		ThemeRegistry registry = new ThemeRegistry();
		Theme theme = Theme.of("name1", ThemeSettings.defaults());
		registry.register(theme);
		assertThat(registry.get("name1")).isSameAs(theme);
		assertThat(registry.get("name2")).isNull();
	}

}
