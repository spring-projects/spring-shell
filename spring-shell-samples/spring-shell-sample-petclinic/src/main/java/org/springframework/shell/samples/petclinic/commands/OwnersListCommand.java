/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.samples.petclinic.commands;

import java.io.PrintWriter;
import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.AbstractCommand;
import org.springframework.shell.samples.petclinic.domain.Owner;

/**
 * Spring Shell command to list Pet clinic owners.
 *
 * @author Mahmoud Ben Hassine
 */
public class OwnersListCommand extends AbstractCommand {

	private final JdbcClient jdbcClient;

	public OwnersListCommand(JdbcClient jdbcClient) {
		super("owners list", "List owners", "Owners", "Command to list owners. Usage: owners list", false);
		this.jdbcClient = jdbcClient;
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) {
		List<@Nullable Owner> owners = this.jdbcClient.sql("SELECT id, first_name, last_name FROM OWNERS")
			.query(new DataClassRowMapper<>(Owner.class))
			.list();
		PrintWriter writer = commandContext.outputWriter();
		for (Owner owner : owners) {
			writer.println(owner);
		}
		writer.flush();
		return ExitStatus.OK;
	}

}
