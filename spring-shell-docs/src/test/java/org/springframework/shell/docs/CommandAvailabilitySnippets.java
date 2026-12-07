/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.context.annotation.Bean;
import org.springframework.shell.core.command.AbstractCommand;
import org.springframework.shell.core.command.CommandOption;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.availability.Availability;
import org.springframework.shell.core.command.availability.AvailabilityProvider;
import org.springframework.stereotype.Component;

class CommandAvailabilitySnippets {

	class Dump1 {

		// tag::availability-method-annotation[]
		@Component
		class MyCommands {

			private boolean connected;

			@Command(name = "connect")
			public void connect(String user, String password) {
				connected = true;
			}

			@Command(name = "download", availabilityProvider = "downloadAvailability")
			public void download() {
				// do something
			}

			@Bean
			public AvailabilityProvider downloadAvailability() {
				return () -> connected ? Availability.available() : Availability.unavailable("you are not connected");
			}

		}
		// end::availability-method-annotation[]

	}

	class Dump2 {

		// tag::availability-method-programmatic[]
		private boolean connected;

		@Bean
		public AbstractCommand connect() {
			return org.springframework.shell.core.command.Command.builder().name("connect").execute(ctx -> {
				CommandOption connectedOption = ctx.getOptionByName("connected");
				this.connected = Boolean.parseBoolean(connectedOption.value());
			});
		}

		@Bean
		public AbstractCommand download() {
			return org.springframework.shell.core.command.Command.builder()
				.name("download")
				.availabilityProvider(
						() -> connected ? Availability.available() : Availability.unavailable("you are not connected"))
				.execute(ctx -> {
					// do something
				});
		}
		// end::availability-method-programmatic[]

	}

}
