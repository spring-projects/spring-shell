/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.annotation.Command;

class WritingSnippets {

	class Dump1 {

		// tag::print-writer[]
		@Command
		public void example(CommandContext ctx) {
			ctx.outputWriter().println("hi");
			ctx.outputWriter().flush();
		}
		// end::print-writer[]

	}

}
