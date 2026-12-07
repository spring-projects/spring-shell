/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.shell.core.command.annotation.EnableCommand;

/**
 * Creates supporting beans for running the Shell.
 *
 * @author Eric Bottard
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
@AutoConfiguration
@ConditionalOnMissingBean(annotation = EnableCommand.class)
@ImportAutoConfiguration({ ApplicationRunnerAutoConfiguration.class, CommandRegistryAutoConfiguration.class,
		JLineShellAutoConfiguration.class, ShellRunnerAutoConfiguration.class, StandardCommandsAutoConfiguration.class,
		UserConfigAutoConfiguration.class })
public class SpringShellAutoConfiguration {

}
