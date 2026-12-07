/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.command;

import java.io.FileWriter;
import java.io.PrintWriter;

import org.springframework.shell.core.command.AbstractCommand;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.CommandOption;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.Script;

/**
 * A command that displays all previously run commands, optionally dumping them to a file
 * readable by {@link Script}.
 *
 * @author Eric Bottard
 * @author Mahmoud Ben Hassine
 */
public class History extends AbstractCommand {

	private final org.jline.reader.History jLineHistory;

	public History(org.jline.reader.History jLineHistory) {
		super("history", "Display or save the history of previously run commands", "Built-In Commands");
		this.jLineHistory = jLineHistory;
	}

	@Override
	public String getHelp() {
		return "Display the history of previously run commands. If a file is specified, write the history to that file instead.";
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) throws Exception {
		PrintWriter outputWriter = commandContext.outputWriter();
		CommandOption fileOption = commandContext.getOptionByName("file");
		if (fileOption == null) {
			jLineHistory.forEach(e -> outputWriter.println(e.line()));
		}
		else {
			String fileName = fileOption.value();
			if (fileName == null || fileName.isEmpty()) {
				throw new IllegalArgumentException("File name must be provided");
			}
			try (FileWriter w = new FileWriter(fileName)) {
				for (org.jline.reader.History.Entry entry : jLineHistory) {
					w.append(entry.line()).append(System.lineSeparator());
				}
			}
			outputWriter.println(String.format("Wrote %d entries to %s", jLineHistory.size(), fileName));
		}
		outputWriter.flush();
		return ExitStatus.OK;
	}

}
