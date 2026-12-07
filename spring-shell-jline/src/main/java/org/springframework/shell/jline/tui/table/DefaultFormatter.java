/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.jline.tui.table;

import org.jspecify.annotations.Nullable;

/**
 * A very simple formatter that uses {@link Object#toString()} and splits on newlines.
 *
 * @author Eric Bottard
 * @author Piotr Olaszewski
 */
public class DefaultFormatter implements Formatter {

	public String[] format(@Nullable Object value) {
		return value == null ? new String[] { "" } : value.toString().split("\n");
	}

}
