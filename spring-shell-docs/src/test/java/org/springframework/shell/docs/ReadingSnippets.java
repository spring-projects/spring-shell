/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.annotation.Command;

class ReadingSnippets {

	class Dump1 {

		// tag::input-reader[]
		@Command
		public void example(CommandContext ctx) throws Exception {
			String name = ctx.inputReader().readInput("Enter your name: ");
			char[] chars = ctx.inputReader().readPassword("Enter new password: ");
			// do something with name and password
		}
		// end::input-reader[]

	}

}
