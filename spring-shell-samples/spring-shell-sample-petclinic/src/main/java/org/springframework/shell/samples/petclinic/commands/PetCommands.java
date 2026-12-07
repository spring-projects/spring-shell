/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.samples.petclinic.commands;

import java.io.PrintWriter;
import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.CommandGroup;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.shell.samples.petclinic.domain.Pet;

@CommandGroup(name = "Pets commands", description = "Commands to manage pets", prefix = "pets")
public class PetCommands {

	private final JdbcClient jdbcClient;

	public PetCommands(JdbcClient jdbcClient) {
		this.jdbcClient = jdbcClient;
	}

	@Command(name = { "list" }, description = "List pets", help = "List pets in Pet Clinic. Usage: pets list")
	public void listPets(CommandContext commandContext) {
		List<@Nullable Pet> pets = jdbcClient.sql("SELECT id, name FROM PETS")
			.query(new DataClassRowMapper<>(Pet.class))
			.list();
		PrintWriter writer = commandContext.outputWriter();
		for (Pet pet : pets) {
			writer.println(pet);
		}
		writer.flush();
	}

	@Command(name = { "info" }, description = "Show detail about a given pet",
			help = "Show the details about a given pet. Usage: pets info --petId=<id>")
	public void showPet(@Option(longName = "petId", description = "The pet ID", required = true) int id,
			CommandContext commandContext) {
		try {
			Pet pet = this.jdbcClient.sql("SELECT * FROM PETS where id = " + id)
				.query(new DataClassRowMapper<>(Pet.class))
				.single();
			commandContext.outputWriter().println(pet);
		}
		catch (EmptyResultDataAccessException exception) {
			commandContext.outputWriter().println("No pet found with ID: " + id);
		}
		finally {
			commandContext.outputWriter().flush();
		}
	}

}