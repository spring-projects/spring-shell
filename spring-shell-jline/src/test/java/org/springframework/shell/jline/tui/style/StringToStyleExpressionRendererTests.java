/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

import java.util.Locale;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;

class StringToStyleExpressionRendererTests {

	private static final Locale LOCALE = Locale.getDefault();

	private static StringToStyleExpressionRenderer renderer;

	@BeforeAll
	static void setup() {
		ThemeRegistry themeRegistry = new ThemeRegistry();
		themeRegistry.register(new Theme() {
			@Override
			public String getName() {
				return "default";
			}

			@Override
			public ThemeSettings getSettings() {
				return ThemeSettings.defaults();
			}
		});
		ThemeResolver themeResolver = new ThemeResolver(themeRegistry, "default");
		renderer = new StringToStyleExpressionRenderer(themeResolver);
	}

	@Test
	void emptyFormatReturnsValue() {
		String value = renderer.toString("fake", null, LOCALE);
		assertThat(value).isEqualTo("fake");
	}

	static Stream<Arguments> truncate() {
		return Stream.of(Arguments.of("0123456789", "truncate-width:6-prefix:2", "01.."),
				Arguments.of("0123456789", "truncate-width:6-prefix:0", "0123.."),
				Arguments.of("0123456789", "truncate-width:11-prefix:0", "0123456789"));
	}

	@ParameterizedTest
	@MethodSource
	void truncate(String value, String expression, String expected) {
		assertThat(renderer.toString(value, expression, LOCALE)).isEqualTo(expected);
	}

	@Test
	void handleMissingPrefix() {
		assertThat(renderer.toString("0123456789", "truncate-width:6", LOCALE)).isEqualTo("0123..");
	}

	@Test
	void handleMissingWidth() {
		assertThat(renderer.toString("0123456789", "truncate-prefix:6", LOCALE)).isEqualTo("0123456789");
	}

}
