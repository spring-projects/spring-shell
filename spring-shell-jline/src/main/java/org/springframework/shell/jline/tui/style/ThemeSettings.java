/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.style;

/**
 * Base class defining a settings for themes.
 *
 * @author Janne Valkealahti
 */
public abstract class ThemeSettings {

	private StyleSettings styleSettings;

	private FigureSettings figureSettings;

	private SpinnerSettings spinnerSettings;

	/**
	 * Creates theme settings with dump styles and figures.
	 */
	public ThemeSettings() {
		this(StyleSettings.dump(), FigureSettings.dump());
	}

	/**
	 * Creates theme settings with styles.
	 * @param styleSettings style settings
	 */
	public ThemeSettings(StyleSettings styleSettings) {
		this(styleSettings, FigureSettings.dump(), SpinnerSettings.dump());
	}

	/**
	 * Creates theme settings with styles and figures.
	 * @param styleSettings style settings
	 * @param figureSettings figure settings
	 */
	public ThemeSettings(StyleSettings styleSettings, FigureSettings figureSettings) {
		this(styleSettings, figureSettings, SpinnerSettings.dump());
	}

	/**
	 * Creates theme settings with styles, figures and spinners.
	 * @param styleSettings style settings
	 * @param figureSettings figure settings
	 * @param spinnerSettings spinner settings
	 */
	public ThemeSettings(StyleSettings styleSettings, FigureSettings figureSettings, SpinnerSettings spinnerSettings) {
		this.styleSettings = styleSettings;
		this.figureSettings = figureSettings;
		this.spinnerSettings = spinnerSettings;
	}

	/**
	 * Gets a {@link StyleSettings}.
	 * @return style settings
	 */
	public StyleSettings styles() {
		return this.styleSettings;
	}

	/**
	 * Gets a {@link FigureSettings}.
	 * @return figure settings
	 */
	public FigureSettings figures() {
		return this.figureSettings;
	}

	/**
	 * Gets a {@link SpinnerSettings}.
	 * @return spinner settings
	 */
	public SpinnerSettings spinners() {
		return this.spinnerSettings;
	}

	/**
	 * Gets a default theme settings.
	 * @return default theme settings
	 */
	public static ThemeSettings defaults() {
		return new DefaultThemeSettings(StyleSettings.defaults(), FigureSettings.defaults(),
				SpinnerSettings.defaults());
	}

	/**
	 * Gets a dump theme settings.
	 * @return dump theme settings
	 */
	public static ThemeSettings dump() {
		return new DefaultThemeSettings();
	}

	private static class DefaultThemeSettings extends ThemeSettings {

		DefaultThemeSettings() {
			super();
		}

		DefaultThemeSettings(StyleSettings styleSettings, FigureSettings figureSettings,
				SpinnerSettings spinnerSettings) {
			super(styleSettings, figureSettings, spinnerSettings);
		}

	}

}
