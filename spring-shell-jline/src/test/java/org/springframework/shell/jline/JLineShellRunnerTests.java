/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline;

import java.io.ByteArrayOutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.nio.charset.StandardCharsets;

import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.impl.DumbTerminal;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.shell.core.command.CommandRegistry;
import org.springframework.shell.core.command.DefaultCommandParser;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNull;

class JLineShellRunnerTests {

	private PipedInputStream pipedInputStream;

	private PipedOutputStream pipedOutputStream;

	private Terminal terminal;

	private JLineInputProvider inputProvider;

	private JLineShellRunner runner;

	@BeforeEach
	void setup() throws Exception {
		this.pipedInputStream = new PipedInputStream();
		this.pipedOutputStream = new PipedOutputStream();
		this.pipedInputStream.connect(this.pipedOutputStream);
		ByteArrayOutputStream consoleOut = new ByteArrayOutputStream();
		this.terminal = new DumbTerminal("terminal", "ansi", this.pipedInputStream, consoleOut, StandardCharsets.UTF_8);
		LineReader lineReader = LineReaderBuilder.builder().terminal(this.terminal).build();
		this.inputProvider = new JLineInputProvider(lineReader);
		CommandRegistry commandRegistry = new CommandRegistry();
		this.runner = new JLineShellRunner(this.inputProvider, new DefaultCommandParser(commandRegistry),
				commandRegistry);
	}

	@AfterEach
	void cleanup() throws Exception {
		this.pipedOutputStream.close();
		this.pipedInputStream.close();
	}

	@Test
	void runShouldExitGracefullyWhenTerminalIsClosed() throws Exception {
		this.terminal.close();
		assertDoesNotThrow(() -> this.runner.run(new String[0]));
	}

	@Test
	void readInputShouldReturnNullWhenTerminalIsClosed() throws Exception {
		this.terminal.close();
		assertNull(this.inputProvider.readInput());
	}

	@Test
	void printShouldNotThrowWhenTerminalIsClosed() throws Exception {
		this.terminal.close();
		assertDoesNotThrow(() -> this.runner.print("anything"));
	}

	@Test
	void flushShouldNotThrowWhenTerminalIsClosed() throws Exception {
		this.terminal.close();
		assertDoesNotThrow(() -> this.runner.flush());
	}

}
