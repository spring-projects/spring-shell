/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(SpringShellProperties.class)
public class ApplicationRunnerAutoConfiguration {

	@Bean
	@ConditionalOnProperty(prefix = "spring.shell.context", name = "close", havingValue = "true")
	public ApplicationReadyEventListener applicationReadyEventListener() {
		return new ApplicationReadyEventListener();
	}

	static class ApplicationReadyEventListener implements ApplicationListener<ApplicationReadyEvent> {

		@Override
		public void onApplicationEvent(ApplicationReadyEvent event) {
			// request context close after application runners so that
			// shell exits in case that context is kept alive
			event.getApplicationContext().close();
		}

	}

}
