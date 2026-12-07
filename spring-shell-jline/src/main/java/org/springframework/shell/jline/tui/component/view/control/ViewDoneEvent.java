/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.view.control;

/**
 * Spesialisation of a {@link ViewEvent} indicating that a {@link View} is done.
 *
 * @author Janne Valkealahti
 */
public interface ViewDoneEvent extends ViewEvent {

	/**
	 * Create a generic event with empty view args.
	 * @param view the view
	 * @return a generic view done event
	 */
	static ViewDoneEvent of(View view) {
		return new GenericViewDoneEvent(view, ViewEventArgs.EMPTY);
	}

	record GenericViewDoneEvent(View view, ViewEventArgs args) implements ViewDoneEvent {
	}

}
