/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.jline.terminal.Terminal;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.shell.jline.tui.component.ViewComponentBuilder;
import org.springframework.shell.jline.tui.component.ViewComponentExecutor;
import org.springframework.shell.jline.tui.component.view.TerminalUI;
import org.springframework.shell.jline.tui.component.view.TerminalUIBuilder;
import org.springframework.shell.jline.tui.component.view.TerminalUICustomizer;
import org.springframework.shell.jline.tui.style.ThemeActive;
import org.springframework.shell.jline.tui.style.ThemeResolver;

@AutoConfiguration
@ConditionalOnClass(TerminalUI.class)
public class TerminalUIAutoConfiguration {

	@Bean
	@Scope("prototype")
	@ConditionalOnMissingBean
	public TerminalUIBuilder terminalUIBuilder(Terminal terminal, ThemeResolver themeResolver, ThemeActive themeActive,
			ObjectProvider<TerminalUICustomizer> customizerProvider) {
		TerminalUIBuilder builder = new TerminalUIBuilder(terminal);
		builder = builder.themeName(themeActive.get());
		builder = builder.themeResolver(themeResolver);
		builder = builder.customizers(customizerProvider.orderedStream().toList());
		return builder;
	}

	@Bean
	@Scope("prototype")
	@ConditionalOnMissingBean
	public ViewComponentBuilder viewComponentBuilder(TerminalUIBuilder terminalUIBuilder,
			ViewComponentExecutor viewComponentExecutor, Terminal terminal) {
		return new ViewComponentBuilder(terminalUIBuilder, viewComponentExecutor, terminal);
	}

	@Bean
	@ConditionalOnMissingBean
	public ViewComponentExecutor viewComponentExecutor() {
		return new ViewComponentExecutor();
	}

}
