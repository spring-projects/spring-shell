/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;
import org.jline.utils.Colors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.shell.jline.tui.component.view.screen.Color;
import org.springframework.shell.jline.tui.style.ThemeResolver.ResolvedValues;

import static org.assertj.core.api.Assertions.assertThat;

class ThemeResolverTests {

	private ThemeResolver themeResolver;

	@BeforeEach
	void setup() {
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
		themeResolver = new ThemeResolver(themeRegistry, "default");
	}

	@Test
	void styleExpression() {
		assertThat(themeResolver.resolveStyleTag(StyleSettings.TAG_TITLE)).isEqualTo("bold");
		assertThat(themeResolver.resolveStyle("bold")).isEqualTo(AttributedStyle.BOLD);
		assertThat(themeResolver.evaluateExpression("@{bold foo}"))
			.isEqualTo(new AttributedString("foo", AttributedStyle.BOLD));
	}

	@Test
	void resolveValuesIndStyle() {
		AttributedStyle s = AttributedStyle.DEFAULT.background(AttributedStyle.BLUE).foreground(AttributedStyle.RED);
		ResolvedValues resolvedValues = ThemeResolver.resolveValues(s);
		assertThat(resolvedValues.background()).isEqualTo(Colors.DEFAULT_COLORS_256[AttributedStyle.BLUE]);
		assertThat(resolvedValues.foreground()).isEqualTo(Colors.DEFAULT_COLORS_256[AttributedStyle.RED]);
	}

	@Test
	void resolveValuesRgbStyle() {
		AttributedStyle s = AttributedStyle.DEFAULT.backgroundRgb(Color.BLUE).foregroundRgb(Color.RED);
		ResolvedValues resolvedValues = ThemeResolver.resolveValues(s);
		assertThat(resolvedValues.background()).isEqualTo(Color.BLUE);
		assertThat(resolvedValues.foreground()).isEqualTo(Color.RED);
	}

	@Test
	void resolveValuesRgbExp() {
		AttributedStyle s = themeResolver.resolveStyle("bg-rgb:#0000FF,fg-rgb:#FF0000");
		ResolvedValues resolvedValues = ThemeResolver.resolveValues(s);
		assertThat(resolvedValues.background()).isEqualTo(Color.BLUE);
		assertThat(resolvedValues.foreground()).isEqualTo(Color.RED);
	}

	@Test
	void resolveValuesIndExp() {
		AttributedStyle s = themeResolver.resolveStyle("bg:blue,fg:red");
		ResolvedValues resolvedValues = ThemeResolver.resolveValues(s);
		assertThat(resolvedValues.background()).isEqualTo(Colors.DEFAULT_COLORS_256[AttributedStyle.BLUE]);
		assertThat(resolvedValues.foreground()).isEqualTo(Colors.DEFAULT_COLORS_256[AttributedStyle.RED]);
	}

	@Test
	void resolveValuesNotDefinedExp() {
		AttributedStyle s = themeResolver.resolveStyle("");
		ResolvedValues resolvedValues = ThemeResolver.resolveValues(s);
		assertThat(resolvedValues.background()).isEqualTo(-1);
		assertThat(resolvedValues.foreground()).isEqualTo(-1);
	}

}
