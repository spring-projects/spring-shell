/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

import java.util.HashMap;
import java.util.Map;

import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TemplateExecutorTests {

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
	void testSimple() {
		TemplateExecutor executor = new TemplateExecutor(themeResolver);
		String template = "<(\"foo\")>";
		AttributedString result = executor.render(template, null);
		AttributedString equalTo = new AttributedStringBuilder().append("foo").toAttributedString();
		assertThat(result).isEqualTo(equalTo);
	}

	@Test
	void testWithExpression() {
		TemplateExecutor executor = new TemplateExecutor(themeResolver);
		String template = "<foo>";
		Map<String, Object> attributes = new HashMap<>();
		attributes.put("foo", "bar");
		AttributedString result = executor.render(template, attributes);
		AttributedString equalTo = new AttributedStringBuilder().append("bar").toAttributedString();
		assertThat(result).isEqualTo(equalTo);
	}

	@Test
	void testWithTheme() {
		TemplateExecutor executor = new TemplateExecutor(themeResolver);
		String template = "<foo; format=\"style-title\">";
		Map<String, Object> attributes = new HashMap<>();
		attributes.put("foo", "bar");
		AttributedString result = executor.render(template, attributes);
		AttributedString equalTo = new AttributedStringBuilder().append("bar", AttributedStyle.DEFAULT.bold())
			.toAttributedString();
		assertThat(result).isEqualTo(equalTo);
	}

	@Test
	void testNullDontStyle() {
		TemplateExecutor executor = new TemplateExecutor(themeResolver);
		String template = "<foo; format=\"style-list-key\">";
		Map<String, Object> attributes = new HashMap<>();
		attributes.put("foo", "bar");
		AttributedString result = executor.render(template, attributes);
		AttributedString equalTo = new AttributedStringBuilder().append("bar").toAttributedString();
		assertThat(result).isEqualTo(equalTo);
	}

}
