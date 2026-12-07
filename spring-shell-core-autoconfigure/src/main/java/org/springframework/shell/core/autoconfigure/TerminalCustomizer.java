/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

/**
 * Callback interface that can be used to customize a {@link Terminal} via its
 * {@link TerminalBuilder}.
 *
 * @author Janne Valkealahti
 */
@FunctionalInterface
public interface TerminalCustomizer {

	/**
	 * Callback to customize a {@link TerminalBuilder} instance.
	 * @param builder the terminal builder
	 */
	void customize(TerminalBuilder builder);

}
