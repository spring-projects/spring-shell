/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import org.springframework.shell.core.utils.Utils;

import java.io.PrintWriter;
import java.util.List;

import static org.springframework.shell.core.command.CommandHelpRenderer.*;

/**
 * A command to display help about all available commands.
 *
 * @author Eric Bottard
 * @author Janne Valkealahti
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 */
public class Help extends AbstractCommand {

	public Help() {
		super("help", "Show help about available commands", "Built-In Commands");
	}

	@Override
	public String getHelp() {
		return "Display help about available commands. If a command is specified, display detailed help about that command.";
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) throws Exception {
		PrintWriter outputWriter = commandContext.outputWriter();
		CommandRegistry commandRegistry = commandContext.commandRegistry();
		String helpMessage = Utils.formatAvailableCommands(commandRegistry);
		List<CommandArgument> arguments = commandContext.parsedInput().arguments();
		String commandName = String.join(" ", arguments.stream().map(CommandArgument::value).toList());
		Command command = commandRegistry.getCommandByName(commandName);
		if (command != null) {
			helpMessage = renderHelp(command);
		}
		else {
			Command aliasCommand = commandRegistry.getCommandByAlias(commandName);
			if (aliasCommand != null) {
				helpMessage = renderHelp(aliasCommand);
			}
		}
		outputWriter.println(helpMessage);
		outputWriter.flush();
		return ExitStatus.OK;
	}

}
