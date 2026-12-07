/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

/**
 * Base interface for view events.
 *
 * @author Janne Valkealahti
 */
public interface ViewEvent {

	View view();

	default ViewEventArgs args() {
		return ViewEventArgs.EMPTY;
	}

}
