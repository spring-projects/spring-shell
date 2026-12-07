/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import org.jspecify.annotations.Nullable;

/**
 * Record representing the definition as well as the runtime information about a command
 * argument.
 *
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 * @since 4.0.0
 */
public record CommandArgument(int index, @Nullable String description, @Nullable String defaultValue,
		@Nullable String value, Class<?> type, boolean variadic) {

	public static CommandArgument.Builder with() {
		return new CommandArgument.Builder();
	}

	public static class Builder {

		private int index = 0;

		private @Nullable String description;

		private @Nullable String defaultValue;

		private @Nullable String value;

		private Class<?> type = Object.class;

		private boolean variadic;

		public CommandArgument.Builder index(int index) {
			this.index = index;
			return this;
		}

		public CommandArgument.Builder description(String description) {
			this.description = description;
			return this;
		}

		public CommandArgument.Builder defaultValue(String defaultValue) {
			this.defaultValue = defaultValue;
			return this;
		}

		public CommandArgument.Builder value(String value) {
			this.value = value;
			return this;
		}

		public CommandArgument.Builder type(Class<?> type) {
			this.type = type;
			return this;
		}

		public CommandArgument.Builder variadic(boolean variadic) {
			this.variadic = variadic;
			return this;
		}

		public CommandArgument build() {
			return new CommandArgument(index, description, defaultValue, value, type, variadic);
		}

	}
}
