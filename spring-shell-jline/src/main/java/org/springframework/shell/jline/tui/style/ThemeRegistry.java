/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.jspecify.annotations.Nullable;

/**
 * Registry which stores {@link Theme}'s with its name.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public class ThemeRegistry {

	private final Map<String, Theme> themes = new HashMap<>();

	/**
	 * Gets a theme from a registry.
	 * @param name the theme name
	 * @return a theme
	 */
	public @Nullable Theme get(String name) {
		return themes.get(name);
	}

	/**
	 * Register a theme.
	 * @param theme the theme
	 */
	public void register(Theme theme) {
		themes.put(theme.getName(), theme);
	}

	/**
	 * Gets all theme names registered.
	 * @return theme names
	 */
	public Set<String> getThemeNames() {
		return themes.keySet();
	}

}
