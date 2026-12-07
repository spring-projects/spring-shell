/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.adapter;

import java.io.PrintWriter;
import java.util.function.Function;

import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.AbstractCommand;

/**
 * An adapter to adapt a {@link Function} as a command. The String output of the function
 * is printed to the command output.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class FunctionCommandAdapter extends AbstractCommand {

	Function<CommandContext, String> commandFunction;

	/**
	 * Create a new {@link FunctionCommandAdapter}.
	 * @param name the name of the command
	 * @param description the description of the command
	 * @param group the group of the command
	 * @param help the help text of the command
	 * @param hidden whether the command is hidden or not
	 * @param commandFunction the function to adapt as a command
	 */
	public FunctionCommandAdapter(String name, String description, String group, String help, boolean hidden,
			Function<CommandContext, String> commandFunction) {
		super(name, description, group, help, hidden);
		this.commandFunction = commandFunction;
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) {
		String commandOutput = this.commandFunction.apply(commandContext);
		PrintWriter outputWriter = commandContext.outputWriter();
		outputWriter.println(commandOutput);
		outputWriter.flush();
		return ExitStatus.OK;
	}

}
