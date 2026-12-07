/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandRegistryTests {

	private final CommandRegistry commandRegistry = new CommandRegistry();

	@Test
	void getCommandByName() {
		// given
		commandRegistry.registerCommand(new Command() {

			@Override
			public String getName() {
				return "cmd1";
			}

			@Override
			public ExitStatus execute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		});
		commandRegistry.registerCommand(new Command() {

			@Override
			public String getName() {
				return "cmd2";
			}

			@Override
			public boolean isHidden() {
				return true;
			}

			@Override
			public ExitStatus execute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		});

		// when
		Command cmd1 = commandRegistry.getCommandByName("cmd1");
		Command cmd2 = commandRegistry.getCommandByName("cmd2");
		Command cmd3 = commandRegistry.getCommandByName("cmd3");

		// then
		assertNotNull(cmd1);
		assertNull(cmd2); // hidden command should not be returned
		assertNull(cmd3); // non-existing command should return null
	}

	@Test
	void getCommandsByPrefix() {
		// given
		commandRegistry.registerCommand(new Command() {

			@Override
			public String getName() {
				return "start";
			}

			@Override
			public ExitStatus execute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		});
		commandRegistry.registerCommand(new Command() {

			@Override
			public String getName() {
				return "status";
			}

			@Override
			public ExitStatus execute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		});
		commandRegistry.registerCommand(new Command() {

			@Override
			public String getName() {
				return "stop";
			}

			@Override
			public boolean isHidden() {
				return true;
			}

			@Override
			public ExitStatus execute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		});

		// when
		var commands = commandRegistry.getCommandsByPrefix("st");

		// then
		assertEquals(2, commands.size());
		assertTrue(commands.stream().anyMatch(cmd -> cmd.getName().equals("start")));
		assertTrue(commands.stream().anyMatch(cmd -> cmd.getName().equals("status")));
	}

	@Test
	void getCommandByAlias() {
		// given
		commandRegistry.registerCommand(new Command() {

			@Override
			public String getName() {
				return "list";
			}

			@Override
			public java.util.List<String> getAliases() {
				return java.util.List.of("ls", "dir");
			}

			@Override
			public ExitStatus execute(CommandContext commandContext) {
				return ExitStatus.OK;
			}
		});

		// when
		Command cmdLs = commandRegistry.getCommandByAlias("ls");
		Command cmdDir = commandRegistry.getCommandByAlias("dir");
		Command cmdUnknown = commandRegistry.getCommandByAlias("unknown");

		// then
		assertNotNull(cmdLs);
		assertEquals("list", cmdLs.getName());
		assertNotNull(cmdDir);
		assertEquals("list", cmdDir.getName());
		assertNull(cmdUnknown);
	}

}