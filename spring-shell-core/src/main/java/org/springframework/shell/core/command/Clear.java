/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import java.io.PrintWriter;

/**
 * ANSI console clear command.
 *
 * @author Eric Bottard
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 */
public class Clear extends AbstractCommand {

	public Clear() {
		super("clear", "Clear the terminal screen", "Built-In Commands");
	}

	@Override
	public String getHelp() {
		return "Clear the terminal screen.";
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) throws Exception {
		PrintWriter printWriter = commandContext.outputWriter();
		printWriter.print("\033[H\033[2J");
		printWriter.flush();
		return ExitStatus.OK;
	}

}
