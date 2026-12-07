/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

/**
 * Interface for selectitem contract in selectors.
 *
 * @author Janne Valkealahti
 */
public interface SelectItem {

	/**
	 * Gets a name.
	 * @return a name
	 */
	String name();

	/**
	 * Gets an item
	 * @return an item
	 */
	String item();

	/**
	 * Returns if item is enabled.
	 * @return if item is enabled
	 */
	boolean enabled();

	/**
	 * Return if the item is selected.
	 * @return if item is selected
	 */
	boolean selected();

	public static SelectItem of(String name, String item) {
		return of(name, item, true, false);
	}

	public static SelectItem of(String name, String item, boolean enabled, boolean selected) {
		return new DefaultSelectItem(name, item, enabled, selected);
	}

}