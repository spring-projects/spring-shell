/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.shell.core.ConsoleInputProvider;
import org.springframework.shell.core.NonInteractiveShellRunner;
import org.springframework.shell.core.ShellRunner;
import org.springframework.shell.core.SystemShellRunner;
import org.springframework.shell.core.command.CommandParser;
import org.springframework.shell.core.command.CommandRegistry;
import org.springframework.shell.core.command.DefaultCommandParser;

@AutoConfiguration
public class ShellRunnerAutoConfiguration {

	@Bean
	@ConditionalOnMissingBean(name = "springShellApplicationRunner")
	public ApplicationRunner springShellApplicationRunner(ShellRunner shellRunner) {
		return args -> shellRunner.run(args.getSourceArgs());
	}

	@Bean
	@ConditionalOnMissingClass("org.springframework.shell.jline.DefaultJLineShellConfiguration")
	@ConditionalOnProperty(prefix = "spring.shell.interactive", name = "enabled", havingValue = "true",
			matchIfMissing = true)
	public ShellRunner systemShellRunner(ConsoleInputProvider consoleInputProvider, CommandParser commandParser,
			CommandRegistry commandRegistry, Environment environment) {
		SystemShellRunner systemShellRunner = new SystemShellRunner(consoleInputProvider, commandParser,
				commandRegistry);
		Boolean debugMode = environment.getProperty("spring.shell.debug.enabled", Boolean.class, false);
		systemShellRunner.setDebugMode(debugMode);
		return systemShellRunner;
	}

	@Bean
	@ConditionalOnMissingClass("org.springframework.shell.jline.DefaultJLineShellConfiguration")
	@ConditionalOnProperty(prefix = "spring.shell.interactive", name = "enabled", havingValue = "false")
	public ShellRunner nonInteractiveShellRunner(CommandParser commandParser, CommandRegistry commandRegistry) {
		return new NonInteractiveShellRunner(commandParser, commandRegistry);
	}

	@Bean
	@ConditionalOnMissingBean
	public ConsoleInputProvider consoleInputProvider() {
		return new ConsoleInputProvider();
	}

	@Bean
	@ConditionalOnMissingBean
	public CommandParser commandParser(CommandRegistry commandRegistry) {
		return new DefaultCommandParser(commandRegistry);
	}

}
