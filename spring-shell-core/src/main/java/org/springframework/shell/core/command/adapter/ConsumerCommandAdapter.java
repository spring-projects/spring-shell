/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.adapter;

import java.util.function.Consumer;

import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.AbstractCommand;

/**
 * An adapter to adapt a {@link Consumer} as a command.
 *
 * @author Mahmoud Ben Hassine
 * @since 4.0.0
 */
public class ConsumerCommandAdapter extends AbstractCommand {

	Consumer<CommandContext> commandExecutor;

	/**
	 * Create a new {@link ConsumerCommandAdapter}.
	 * @param name the name of the command
	 * @param description the description of the command
	 * @param group the group of the command
	 * @param help the help text of the command
	 * @param hidden whether the command is hidden or not
	 * @param commandExecutor the consumer to adapt as a command
	 */
	public ConsumerCommandAdapter(String name, String description, String group, String help, boolean hidden,
			Consumer<CommandContext> commandExecutor) {
		super(name, description, group, help, hidden);
		this.commandExecutor = commandExecutor;
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) {
		this.commandExecutor.accept(commandContext);
		return ExitStatus.OK;
	}

}
