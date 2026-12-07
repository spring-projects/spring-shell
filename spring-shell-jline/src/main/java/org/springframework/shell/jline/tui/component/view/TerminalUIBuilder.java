/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

import org.jline.terminal.Terminal;

import org.jspecify.annotations.Nullable;
import org.springframework.shell.jline.tui.style.ThemeResolver;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

/**
 * Builder that can be used to configure and create a {@link TerminalUI}.
 *
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 */
public class TerminalUIBuilder {

	private final Terminal terminal;

	private final Set<TerminalUICustomizer> customizers;

	private final @Nullable ThemeResolver themeResolver;

	private final @Nullable String themeName;

	/**
	 * Create a new {@link TerminalUIBuilder} instance.
	 * @param terminal the terminal
	 * @param customizers any {@link TerminalUICustomizer TerminalUICustomizers} that
	 * should be applied when the {@link TerminalUI} is built
	 */
	public TerminalUIBuilder(Terminal terminal, TerminalUICustomizer... customizers) {
		this.terminal = terminal;
		this.customizers = copiedSetOf(customizers);
		this.themeResolver = null;
		this.themeName = null;
	}

	/**
	 * Create a new {@link TerminalUIBuilder} instance.
	 * @param terminal the terminal
	 * @param customizers any {@link TerminalUICustomizer TerminalUICustomizers} that
	 * should be applied when the {@link TerminalUI} is built
	 * @param themeResolver the theme resolver
	 * @param themeName the theme name
	 */
	public TerminalUIBuilder(Terminal terminal, Set<TerminalUICustomizer> customizers,
			@Nullable ThemeResolver themeResolver, @Nullable String themeName) {
		this.terminal = terminal;
		this.customizers = customizers;
		this.themeResolver = themeResolver;
		this.themeName = themeName;
	}

	/**
	 * Sets a {@link ThemeResolver} for {@link TerminalUI} to build.
	 * @param themeResolver the theme resolver
	 * @return a new builder instance
	 */
	public TerminalUIBuilder themeResolver(ThemeResolver themeResolver) {
		return new TerminalUIBuilder(terminal, customizers, themeResolver, themeName);
	}

	/**
	 * Sets a {@code theme name} for {@link TerminalUI} to build.
	 * @param themeName the theme name
	 * @return a new builder instance
	 */
	public TerminalUIBuilder themeName(String themeName) {
		return new TerminalUIBuilder(terminal, customizers, themeResolver, themeName);
	}

	/**
	 * Set the {@link TerminalUICustomizer TerminalUICustomizer} that should be applied to
	 * the {@link TerminalUI}. Customizers are applied in the order that they were added
	 * after builder configuration has been applied. Setting this value will replace any
	 * previously configured customizers.
	 * @param customizers the customizers to set
	 * @return a new builder instance
	 */
	public TerminalUIBuilder customizers(Collection<? extends TerminalUICustomizer> customizers) {
		Assert.notNull(customizers, "Customizers must not be null");
		return new TerminalUIBuilder(terminal, copiedSetOf(customizers), themeResolver, themeName);
	}

	/**
	 * Build a new {@link TerminalUI} instance and configure it using this builder.
	 * @return a configured {@link TerminalUI} instance.
	 */
	public TerminalUI build() {
		return configure(new TerminalUI(terminal));
	}

	/**
	 * Configure the provided {@link TerminalUI} instance using this builder.
	 * @param <T> the type of terminal ui
	 * @param terminalUI the {@link TerminalUI} to configure
	 * @return the terminal ui instance
	 */
	public <T extends TerminalUI> T configure(T terminalUI) {
		if (themeResolver != null) {
			terminalUI.setThemeResolver(themeResolver);
		}
		if (StringUtils.hasText(themeName)) {
			terminalUI.setThemeName(themeName);
		}
		if (!CollectionUtils.isEmpty(customizers)) {
			for (TerminalUICustomizer customizer : customizers) {
				customizer.customize(terminalUI);
			}
		}
		return terminalUI;
	}

	@SuppressWarnings("unchecked")
	private <T> Set<T> copiedSetOf(T... items) {
		return copiedSetOf(Arrays.asList(items));
	}

	private <T> Set<T> copiedSetOf(Collection<? extends T> collection) {
		return Collections.unmodifiableSet(new LinkedHashSet<>(collection));
	}

}
