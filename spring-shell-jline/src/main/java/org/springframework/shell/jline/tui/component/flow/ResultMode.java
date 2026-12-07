/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.component.flow;

/**
 * Enumeration of a modes instructing how {@code resultValue} is handled.
 *
 * @author Janne Valkealahti
 */
public enum ResultMode {

	/**
	 * Blindly accept a given {@code resultValue} resulting component run to be skipped
	 * and value set as a result automatically.
	 */
	ACCEPT,

	/**
	 * Verify a given {@code resultValue} with a component run. It is up to a component to
	 * define how it's done but usually result value is set as a default value which
	 * allows user to just continue.
	 */
	VERIFY

}