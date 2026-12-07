/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.springframework.shell.core.command.CommandRegistry;

/**
 * Interface to customize a {@link CommandRegistry}.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@FunctionalInterface
public interface CommandRegistryCustomizer {

	/**
	 * Customize a command catalog.
	 * @param commandRegistry a command catalog
	 */
	void customize(CommandRegistry commandRegistry);

}
