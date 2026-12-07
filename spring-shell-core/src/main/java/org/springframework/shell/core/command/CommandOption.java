/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import org.jspecify.annotations.Nullable;
import org.springframework.util.StringUtils;

/**
 * Record representing the definition as well as the runtime information about a command
 * option.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 */
public record CommandOption(char shortName, @Nullable String longName, @Nullable String description,
		@Nullable Boolean required, @Nullable String defaultValue, @Nullable String value, Class<?> type) {

	public boolean isOptionEqual(String optionName) {
		return StringUtils.hasLength(longName) && optionName.equals("--" + longName)
				|| shortName != ' ' && optionName.equals("-" + shortName);
	}

	public static Builder with() {
		return new Builder();
	}

	public static class Builder {

		private char shortName = ' ';

		private @Nullable String longName;

		private @Nullable String description;

		private @Nullable Boolean required;

		private @Nullable String defaultValue;

		private @Nullable String value;

		private Class<?> type = Object.class;

		public Builder shortName(char shortName) {
			this.shortName = shortName;
			return this;
		}

		public Builder longName(String longName) {
			this.longName = longName;
			return this;
		}

		public Builder description(String description) {
			this.description = description;
			return this;
		}

		public Builder required(Boolean required) {
			this.required = required;
			return this;
		}

		public Builder defaultValue(String defaultValue) {
			this.defaultValue = defaultValue;
			return this;
		}

		public Builder value(String value) {
			this.value = value;
			return this;
		}

		public Builder type(Class<?> type) {
			this.type = type;
			return this;
		}

		public CommandOption build() {
			return new CommandOption(shortName, longName, description, required, defaultValue, value, type);
		}

	}
}
