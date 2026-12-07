/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.docs;

import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.CommandContext;

public class CommandContextSnippets {

	// tag::command-context[]
	@Command(name = "hello")
	public void sayHello(CommandContext commandContext) {
		// use command context to get options, arguments and output writer
	}
	// end::command-context[]

}
