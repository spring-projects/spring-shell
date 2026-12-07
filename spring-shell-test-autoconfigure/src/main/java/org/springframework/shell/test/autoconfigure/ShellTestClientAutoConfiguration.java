/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.test.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.shell.core.command.CommandParser;
import org.springframework.shell.core.command.CommandRegistry;
import org.springframework.shell.core.command.DefaultCommandParser;
import org.springframework.shell.test.ShellTestClient;

/**
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@AutoConfiguration
public class ShellTestClientAutoConfiguration {

	@Bean
	@ConditionalOnMissingBean
	ShellTestClient shellTestClient(CommandParser commandParser, CommandRegistry commandRegistry) {
		return new ShellTestClient(commandParser, commandRegistry);
	}

	@Bean
	@ConditionalOnMissingBean
	public CommandRegistry commandRegistry() {
		return new CommandRegistry();
	}

	@Bean
	@ConditionalOnMissingBean
	public CommandParser commandParser(CommandRegistry commandRegistry) {
		return new DefaultCommandParser(commandRegistry);
	}

}
