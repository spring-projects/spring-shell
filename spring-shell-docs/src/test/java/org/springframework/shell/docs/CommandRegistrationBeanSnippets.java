/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.context.annotation.Bean;
import org.springframework.shell.core.command.Command;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.AbstractCommand;

public class CommandRegistrationBeanSnippets {

	class Dump1 {

		// tag::plain[]
		@Bean
		Command myCommand() {
			return Command.builder().name("mycommand").execute(context -> {
				context.outputWriter().println("This is my command!");
			});
		}
		// end::plain[]

	}

	class Dump2 {

		// tag::abstractcommand[]
		@Bean
		Command myCommand() {
			return new AbstractCommand("mycommand", "This is my command") {
				@Override
				public ExitStatus doExecute(CommandContext commandContext) {
					println("This is my command!", commandContext);
					return ExitStatus.OK;
				}
			};
		}
		// end::abstractcommand[]

	}

}
