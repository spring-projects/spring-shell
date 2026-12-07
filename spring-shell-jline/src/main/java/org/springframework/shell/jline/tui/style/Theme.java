/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

/**
 * Contract representing a theme with its name and settings.
 *
 * {@link Theme} is a concept where you can request a {@code style} by using a theme
 * {@code tag}. At this point an actual style is not known as it's going to get resolved
 * from an enable {@code theme}.
 *
 * @author Janne Valkealahti
 */
public interface Theme {

	/**
	 * Gets a theme name.
	 * @return a theme name.
	 */
	String getName();

	/**
	 * Gets a theme settings.
	 * @return a theme settings
	 */
	ThemeSettings getSettings();

	/**
	 * Create a {@link Theme}.
	 * @param name the theme name
	 * @param themeSettings the theme settings
	 * @return a theme
	 */
	public static Theme of(String name, ThemeSettings themeSettings) {
		return new Theme() {

			@Override
			public String getName() {
				return name;
			}

			@Override
			public ThemeSettings getSettings() {
				return themeSettings;
			}
		};
	}

}
