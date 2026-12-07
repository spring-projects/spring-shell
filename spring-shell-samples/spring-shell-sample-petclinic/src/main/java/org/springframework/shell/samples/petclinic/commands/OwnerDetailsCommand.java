/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.samples.petclinic.commands;

import java.io.PrintWriter;
import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.CommandOption;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.AbstractCommand;
import org.springframework.shell.samples.petclinic.domain.Owner;

/**
 * Spring Shell command to show the details of a Pet clinic owner.
 *
 * @author Mahmoud Ben Hassine
 */
public class OwnerDetailsCommand extends AbstractCommand {

	private final JdbcClient jdbcClient;

	public OwnerDetailsCommand(JdbcClient jdbcClient) {
		super("owners info", "Show details of a given owner", "Owners",
				"show the details of a given owner. Usage: owners info --ownerId=<id>", false);
		this.jdbcClient = jdbcClient;
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) {
		PrintWriter writer = commandContext.outputWriter();
		if (commandContext.parsedInput().options().isEmpty()) {
			writer.println("Owner ID is required");
			writer.println("Usage: owners info --ownerId=<id>");
			writer.flush();
			return ExitStatus.USAGE_ERROR;
		}
		CommandOption commandOption = commandContext.parsedInput().options().get(0);
		String longName = commandOption.longName();
		if (!"ownerId".equalsIgnoreCase(longName)) {
			writer.println("Unrecognized option: " + longName);
			writer.println("Usage: owners info --ownerId=<id>");
			writer.flush();
			return ExitStatus.USAGE_ERROR;
		}
		String ownerId = commandOption.value();
		try {
			Integer.parseInt(ownerId);
		}
		catch (NumberFormatException e) {
			writer.println("Invalid owner ID: " + ownerId + ". It must be a number.");
			writer.println("Usage: owners info --ownerId=<id>");
			writer.flush();
			return ExitStatus.USAGE_ERROR;
		}
		try {
			Owner owner = this.jdbcClient.sql("SELECT * FROM OWNERS where id = " + ownerId)
				.query(new DataClassRowMapper<>(Owner.class))
				.single();
			writer.println(owner);
		}
		catch (EmptyResultDataAccessException exception) {
			writer.println("No owner found with ID: " + ownerId);
		}
		finally {
			writer.flush();
		}
		return ExitStatus.OK;
	}

	@Override
	public List<CommandOption> getOptions() {
		CommandOption ownerIdOption = CommandOption.with()
			.longName("ownerId")
			.description("The ID of the owner")
			.required(true)
			.build();
		return List.of(ownerIdOption);
	}

}
