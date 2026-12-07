/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.jline.JLineInputProvider;
import org.springframework.shell.jline.PromptProvider;
import org.springframework.test.util.ReflectionTestUtils;

public class CustomPromptProviderAutoConfigurationTests {

	@Test
	void testCustomPromptProviderAutoConfiguration() {
		// given
		ApplicationContextRunner contextRunner = new ApplicationContextRunner()
			.withUserConfiguration(SpringShellApplication.class)
			.withConfiguration(AutoConfigurations.of(SpringShellAutoConfiguration.class))
			.withPropertyValues("spring.shell.interactive.enabled=true");

		// when
		contextRunner.run(context -> {
			// then
			assert (context.getBeansOfType(JLineInputProvider.class).size() == 1);
			JLineInputProvider jLineInputProvider = context.getBean(JLineInputProvider.class);
			PromptProvider promptProvider = (PromptProvider) ReflectionTestUtils.getField(jLineInputProvider,
					"promptProvider");
			AttributedString prompt = promptProvider.getPrompt();
			Assertions.assertEquals("myprompt:>", prompt.toString());
		});

	}

	@SpringBootApplication
	static class SpringShellApplication {

		@Command
		public void hi() {
			System.out.println("Hello world!");
		}

		@Bean
		public PromptProvider myPromptProvider() {
			return () -> new AttributedString("myprompt:>", AttributedStyle.DEFAULT.foreground(AttributedStyle.YELLOW));
		}

	}

}
