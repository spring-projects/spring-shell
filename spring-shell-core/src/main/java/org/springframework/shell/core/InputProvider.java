/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import org.jspecify.annotations.Nullable;

/**
 * To be implemented by components able to provide a "line" of user input, whether
 * interactively or by batch.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 */
public interface InputProvider {

	/**
	 * Return text entered by user to invoke commands.
	 * @return user input line or {@literal null} if end of input is reached
	 * @throws Exception on error
	 */
	@Nullable String readInput() throws Exception;

}
