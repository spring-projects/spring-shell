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
import org.springframework.shell.samples.petclinic.domain.Vet;

/**
 * Spring Shell command to list Pet clinic veterinarians.
 *
 * @author Mahmoud Ben Hassine
 */
public class VetsListCommand extends AbstractCommand {

	private final JdbcClient jdbcClient;

	public VetsListCommand(JdbcClient jdbcClient) {
		super("vets list", "List veterinarians", "Vets", "Command to list veterinarians. Usage: vets list", false);
		this.jdbcClient = jdbcClient;
	}

	@Override
	public ExitStatus doExecute(CommandContext commandContext) {
		List<@Nullable Vet> vets = this.jdbcClient.sql("SELECT id, first_name, last_name FROM VETS")
			.query(new DataClassRowMapper<>(Vet.class))
			.list();
		PrintWriter writer = commandContext.outputWriter();
		for (Vet vet : vets) {
			writer.println(vet);
		}
		writer.flush();

		return ExitStatus.OK;
	}

}
