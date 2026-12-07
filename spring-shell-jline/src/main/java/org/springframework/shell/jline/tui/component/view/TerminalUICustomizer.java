/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view;

/**
 * Callback interface that can be used to customize a {@link TerminalUI}.
 *
 * @author Janne Valkealahti
 * @see TerminalUIBuilder
 */
@FunctionalInterface
public interface TerminalUICustomizer {

	/**
	 * Callback to customize a {@link TerminalUI} instance.
	 * @param terminalUI the terminal ui to customize
	 */
	void customize(TerminalUI terminalUI);

}
