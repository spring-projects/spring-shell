/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline;

import java.io.Console;
import java.io.PrintWriter;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.jline.reader.LineReader;
import org.jline.terminal.Terminal;

import org.springframework.shell.core.InputReader;
import org.springframework.shell.core.InteractiveShellRunner;
import org.springframework.shell.core.command.CommandParser;
import org.springframework.shell.core.command.CommandRegistry;

/**
 * Interactive shell runner based on the JVM's system {@link Console}.
 *
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 * @since 4.0.0
 */
public class JLineShellRunner extends InteractiveShellRunner {

	private static final Log log = LogFactory.getLog(JLineShellRunner.class);

	private final LineReader lineReader;

	/**
	 * Create a new {@link JLineShellRunner} instance.
	 * @param inputProvider the JLine input provider
	 * @param commandParser the command parser
	 * @param commandRegistry the command registry
	 */
	public JLineShellRunner(JLineInputProvider inputProvider, CommandParser commandParser,
			CommandRegistry commandRegistry) {
		super(inputProvider, commandParser, commandRegistry);
		this.lineReader = inputProvider.getLineReader();
	}

	@Override
	public void print(String message) {
		ignoringClosedTerminal(() -> this.lineReader.getTerminal().writer().println(message));
	}

	@Override
	public void flush() {
		ignoringClosedTerminal(() -> this.lineReader.getTerminal().flush());
	}

	private void ignoringClosedTerminal(Runnable action) {
		try {
			action.run();
		}
		catch (IllegalStateException ex) {
			if (ex.getMessage() == null || !ex.getMessage().contains("closed")) {
				throw ex;
			}
		}
	}

	@Override
	public PrintWriter getWriter() {
		return this.lineReader.getTerminal().writer();
	}

	@Override
	public InputReader getReader() {
		return new JLineInputReader(this.lineReader);
	}

	/**
	 * Raise {@code INT} on the terminal so the blocked {@link LineReader#readLine()}
	 * throws.
	 */
	@Override
	protected void wakeup() {
		try {
			this.lineReader.getTerminal().raise(Terminal.Signal.INT);
		}
		catch (Exception ex) {
			if (log.isDebugEnabled()) {
				log.debug("Failed to raise INT on terminal to wake up line reader", ex);
			}
		}
	}

}
