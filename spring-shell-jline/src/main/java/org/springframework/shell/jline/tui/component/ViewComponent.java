/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component;

import org.jline.terminal.Size;
import org.jline.terminal.Terminal;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.springframework.shell.jline.tui.component.message.ShellMessageBuilder;
import org.springframework.shell.jline.tui.component.view.TerminalUI;
import org.springframework.shell.jline.tui.component.view.control.View;
import org.springframework.shell.jline.tui.component.view.control.ViewDoneEvent;
import org.springframework.shell.jline.tui.component.view.event.EventLoop;
import org.springframework.shell.jline.tui.geom.Rectangle;
import org.springframework.util.Assert;

/**
 * Handles view execution in a non-fullscreen setup.
 *
 * @author Janne Valkealahti
 */
public class ViewComponent {

	private final static Log log = LogFactory.getLog(ViewComponent.class);

	private final Terminal terminal;

	private final View view;

	private EventLoop eventLoop;

	private TerminalUI terminalUI;

	private boolean useTerminalWidth = true;

	private ViewComponentExecutor viewComponentExecutor;

	/**
	 * Construct view component with a given {@link Terminal} and {@link View}.
	 * @param terminal the terminal
	 * @param view the main view
	 */
	public ViewComponent(TerminalUI terminalUI, Terminal terminal, ViewComponentExecutor viewComponentExecutor,
			View view) {
		Assert.notNull(terminalUI, "terminal ui must be set");
		Assert.notNull(terminal, "terminal must be set");
		Assert.notNull(view, "view must be set");
		this.terminalUI = terminalUI;
		this.terminal = terminal;
		this.view = view;
		this.viewComponentExecutor = viewComponentExecutor;
		this.eventLoop = terminalUI.getEventLoop();
		view.setEventLoop(this.eventLoop);
	}

	/**
	 * Run a component asyncronously. Returned state can be used to wait, cancel or see
	 * its completion status.
	 * @return run state
	 */
	public ViewComponentRun runAsync() {
		ViewComponentRun run = viewComponentExecutor.start(() -> {
			runBlocking();
		});
		return run;
	}

	/**
	 * Run a view execution loop.
	 */
	public void runBlocking() {
		log.debug("Start run()");
		eventLoop.onDestroy(eventLoop.viewEvents(ViewDoneEvent.class, view).subscribe(event -> {
			exit();
		}));
		view.setEventLoop(eventLoop);
		Size terminalSize = terminal.getSize();
		Rectangle rect = view.getRect();
		if (useTerminalWidth) {
			view.setRect(rect.x(), rect.y(), terminalSize.getColumns() - rect.x(), rect.height());
		}
		terminalUI.setRoot(view, false);
		terminalUI.run();
		log.debug("End run()");
	}

	/**
	 * Sets if full terminal width should be used for a view. Defaults to {@code true}.
	 * @param useTerminalWidth the use terminal width flag
	 */
	public void setUseTerminalWidth(boolean useTerminalWidth) {
		this.useTerminalWidth = useTerminalWidth;
	}

	/**
	 * Gets an {@link EventLoop} associated with this view component.
	 * @return event loop with this view component
	 */
	public EventLoop getEventLoop() {
		return eventLoop;
	}

	/**
	 * Request exit from an execution loop.
	 */
	public void exit() {
		eventLoop.dispatch(ShellMessageBuilder.ofInterrupt());
	}

	/**
	 * Represent run state of an async run of a component.
	 */
	public interface ViewComponentRun {

		/**
		 * Await component termination.
		 */
		void await();

		/**
		 * Cancel component run.
		 */
		void cancel();

		/**
		 * Returns {@code true} if component run has completed.
		 * @return {@code true} if component run has completed
		 */
		boolean isDone();

	}

}
