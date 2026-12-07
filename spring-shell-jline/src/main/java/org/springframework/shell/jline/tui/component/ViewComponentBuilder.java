/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component;

import org.jline.terminal.Terminal;

import org.springframework.shell.jline.tui.component.view.TerminalUIBuilder;
import org.springframework.shell.jline.tui.component.view.control.View;

/**
 * Builder that can be used to configure and create a {@link ViewComponent}.
 *
 * @author Janne Valkealahti
 */
public class ViewComponentBuilder {

	private final TerminalUIBuilder terminalUIBuilder;

	private final ViewComponentExecutor viewComponentExecutor;

	private final Terminal terminal;

	public ViewComponentBuilder(TerminalUIBuilder terminalUIBuilder, ViewComponentExecutor viewComponentExecutor,
			Terminal terminal) {
		this.terminalUIBuilder = terminalUIBuilder;
		this.viewComponentExecutor = viewComponentExecutor;
		this.terminal = terminal;
	}

	/**
	 * Build a new {@link ViewComponent} instance and configure it using this builder.
	 * @param view the view to use with view component
	 * @return a configured {@link ViewComponent} instance.
	 */
	public ViewComponent build(View view) {
		return new ViewComponent(terminalUIBuilder.build(), terminal, viewComponentExecutor, view);
	}

}
