/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.context;

import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.stream.Stream;

/**
 * Contract for base component context having access to basic key/value pairs. This is a
 * base context which components can extend to provide their own component spesific
 * contexts.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public interface ComponentContext<C extends ComponentContext<C>> {

	/**
	 * Gets an empty context.
	 * @param <C> the type of context
	 * @return empty context
	 */
	static <C extends ComponentContext<C>> ComponentContext<C> empty() {
		return new BaseComponentContext<>();
	}

	/**
	 * Gets a value from a context.
	 * @param <T> the type of context
	 * @param key the key
	 * @return a value
	 */
	<T> T get(Object key);

	/**
	 * Gets a value from a context with a given type to get cast to.
	 * @param <T> the type of context
	 * @param key the key
	 * @param type the class type
	 * @return a value
	 */
	<T> T get(Object key, Class<T> type);

	/**
	 * Check if a context contains a key with a value. A key mapped to a {@code null}
	 * value is not considered contained, so {@link #get(Object)} succeeds whenever this
	 * method returns {@code true}.
	 * @param key the key
	 * @return true if context contains key with a value
	 */
	boolean containsKey(Object key);

	/**
	 * Put an entry into a context.
	 * @param key the entry key
	 * @param value the entry value
	 * @return a context
	 */
	ComponentContext<C> put(Object key, Object value);

	/**
	 * Stream key/value pairs from this {@link ComponentContext}
	 * @return a {@link Stream} of key/value pairs held by this context
	 */
	Stream<Map.Entry<Object, Object>> stream();

	/**
	 * Get terminal width.
	 * @return a terminal width
	 */
	@Nullable Integer getTerminalWidth();

	/**
	 * Set terminal width.
	 * @param terminalWidth the width
	 */
	void setTerminalWidth(Integer terminalWidth);

	/**
	 * Gets context values as a map. Every context implementation can do their own model
	 * as essentially what matter is a one coming out from a last child which is one most
	 * likely to feed into a template engine.
	 * @return map of context values
	 */
	Map<String, @Nullable Object> toTemplateModel();

}
