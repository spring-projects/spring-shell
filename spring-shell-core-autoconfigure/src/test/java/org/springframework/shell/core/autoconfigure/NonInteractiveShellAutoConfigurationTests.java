/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.shell.core.NonInteractiveShellRunner;
import org.springframework.shell.core.ShellRunner;
import org.springframework.shell.core.command.annotation.Command;

public class NonInteractiveShellAutoConfigurationTests {

	@Test
	void testNonInteractiveShellAutoConfiguration() {
		// given
		ApplicationContextRunner contextRunner = new ApplicationContextRunner()
			.withUserConfiguration(SpringShellApplication.class)
			.withConfiguration(AutoConfigurations.of(SpringShellAutoConfiguration.class))
			.withPropertyValues("spring.shell.interactive.enabled=false");

		// when
		contextRunner.run(context -> {
			// then
			assert (context.getBeansOfType(ShellRunner.class).size() == 1);
			ShellRunner shellRunner = context.getBean(ShellRunner.class);
			Assertions.assertInstanceOf(NonInteractiveShellRunner.class, shellRunner);
		});

	}

	@SpringBootApplication
	static class SpringShellApplication {

		@Command
		public void hi() {
			System.out.println("Hello world!");
		}

	}

}
